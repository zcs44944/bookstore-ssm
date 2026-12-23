package com.bookStore.admin.product.handler;


import com.bookStore.admin.product.service.IBookService;
import com.bookStore.commons.beans.*;
import com.bookStore.utils.IdUtils;
import com.bookStore.utils.PageModel;
import jxl.Workbook;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;
import org.apache.commons.io.FileUtils;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.*;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/21
 */
@Controller
@RequestMapping("/admin/product")
public class BookHandler {

    @Autowired
    private IBookService bookService;

    @RequestMapping("/findProduct.do")
    public String findProduct(@RequestParam(defaultValue = "1")int pageIndex, Product product, Double minprice, Double maxprice, Model model,HttpServletRequest request){

        PageModel pageModel=new PageModel();
        pageModel.setPageIndex(pageIndex);

        int count=bookService.findProductCount(product,minprice,maxprice);
        pageModel.setRecordCount(count);


        List<Product> products=bookService.findProduct(pageModel,product,minprice,maxprice);
        model.addAttribute("ps",products);
        model.addAttribute("pageModel",pageModel);
        model.addAttribute("product",product);
        model.addAttribute("minprice",minprice);
        model.addAttribute("maxprice",maxprice);
        return "/admin/products/list.jsp";
    }

    @RequestMapping("/modifyProductById.do")
    public String modifyProductById(Product product,String flag,Model model) throws IOException {
        if(flag!=null){
            product=bookService.findProductById(product.getId());
            model.addAttribute("p",product);
            return "/admin/products/edit.jsp";
        }else {
            if (!product.getFile().isEmpty()) {
                Product target = bookService.findProductById(product.getId());
                String path = "D:/Projects/bookStore/src/main/webapp/productImg";
                String filename=target.getImgurl();
                File file = new File(path,filename);
                file.delete();
                filename = IdUtils.getUUID() + "-" + product.getFile().getOriginalFilename();
                if(filename.endsWith(".jpg")||filename.endsWith(".png")){
                    product.getFile().transferTo(new File(path+File.separator+filename));
                    product.setImgurl("/productImg/"+filename);
                }else {
                    model.addAttribute("message","上传附件失败！");
                    return "/admin/products/error.jsp";
                }
            }

            bookService.modifyProduct(product);
            return "redirect:/admin/product/findProduct.do";


        }
    }

    @RequestMapping("/addProduct.do")
    public String addProduct(Product product, Model model, HttpSession session,HttpServletRequest request) throws IOException {

        String path ="D:/Projects/bookStore/src/main/webapp/productImg";

        //上传到服务器
       /* String path=session.getServletContext().getRealPath("/productImg");*/
        File upload = new File(path);

        if (!upload.exists()) {
            upload.mkdirs();
        }
        String filename = IdUtils.getUUID() + "-" + product.getFile().getOriginalFilename();
        if(filename.endsWith(".jpg")||filename.endsWith(".png")){
            product.getFile().transferTo(new File(path+File.separator+filename));
            product.setId(IdUtils.getUUID());
            product.setImgurl("/productImg/"+filename);
            bookService.addProduct(product);
            return "redirect:/admin/product/findProduct.do";
        }else {
            model.addAttribute("message","上传附件失败！");
            return "/admin/products/error.jsp";
        }
    }

    @RequestMapping("/removeProduct.do")
    public String removeProduct(String id,Model model){


            Product target = bookService.findProductById(id);
            String path = "D:/Projects/bookStore/src/main/webapp";
            String filename=target.getImgurl();
            File file = new File(path,filename);
            if (file.exists()) {
                file.delete();
            }
            int rows=bookService.removeProductById(id);
            if(rows>0){
                return "redirect:/admin/product/findProduct.do";
            }else{
                model.addAttribute("message","删除图书失败！");
                return "/admin/products/error.jsp";
            }
    }

    @RequestMapping("/download.do")
    public void download(String year, String month, HttpServletResponse response,HttpServletRequest request) throws IOException {



        List<Orderitem> tops=bookService.download(year,month);

        String fileName = year+"年"+month+"月销售榜单";
        String sheetName=month+"月销售榜单";
        String titleName=year+"年"+month+"月销售榜单";
        String[] columnName={"商品名称","商品销量"};

        String[][] dataList =new String[tops.size()][2];
        for(int i=0;i<tops.size();i++){
            dataList[i][0]=tops.get(i).getProduct().getName();
            dataList[i][1]=String.valueOf(tops.get(i).getBuynum());
        }

        HSSFWorkbook wb=new HSSFWorkbook();
        HSSFSheet sheet=wb.createSheet(sheetName);
        HSSFRow row1=sheet.createRow(0);
        HSSFCell cell=row1.createCell(0);
        sheet.addMergedRegion(new CellRangeAddress(0,0,0,1));
        cell.setCellValue(titleName);

        HSSFRow row=sheet.createRow(1);
        for(int i=0;i<2;i++){
            row.createCell(i).setCellValue(columnName[i]);
        }

        for(int i=0;i<dataList.length;i++){
            row=sheet.createRow(i+2);
            for(int j=0;j<2;j++){
                row.createCell(j).setCellValue(dataList[i][j]);
            }
        }

        String filename=fileName+".xls";
        filename=processFileName(request,filename);
        response.setContentType("application/ms-excel;charset=UTF-8");
        response.setHeader("content-Disposition","attachment;filename="+filename);
        OutputStream out=response.getOutputStream();
        wb.write(out);
    }
   //解决浏览器乱码
    public String processFileName(HttpServletRequest request, String fileNames) {
        String codedfilename = null;
        try {
            String agent = request.getHeader("USER-AGENT");
            if (null != agent && -1 != agent.indexOf("MSIE") || null != agent
                    && -1 != agent.indexOf("Trident")) {// ie

                String name = java.net.URLEncoder.encode(fileNames, "UTF8");

                codedfilename = name;
            } else if (null != agent && -1 != agent.indexOf("Mozilla")) {// 火狐,chrome等

                codedfilename = new String(fileNames.getBytes("UTF-8"), "iso-8859-1");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return codedfilename;
    }

}
