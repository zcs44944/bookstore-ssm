package com.bookStore.client.product.handler;

import com.bookStore.client.product.service.IProductService;
import com.bookStore.commons.beans.Notice;
import com.bookStore.commons.beans.Product;
import com.bookStore.utils.PageModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/client/product")
public class ProductHandler {

   @Autowired
    private IProductService productService;

   @RequestMapping("/findBookByCategory.do")
    public String findBookByCategory(@RequestParam(defaultValue = "1") int pageIndex, String category, Model model){

       if(category!=null && category!=""){
           PageModel pageModel = new PageModel();
           pageModel.setPageIndex(pageIndex);

           int count = productService.findBookCount(category);
           pageModel.setRecordCount(count);

           List<Product> products = productService.findBookByCategory(pageModel, category);
           model.addAttribute("count", count);
           model.addAttribute("products", products);
           model.addAttribute("category", category);
           model.addAttribute("pageModel", pageModel);
           return "/client/product_list.jsp";
       }else {
           return "/index.jsp";
       }

   }

   @RequestMapping("/findProductById.do")
    public String findProductById(String id,Model model){
       Product product=productService.findProductById(id);
       model.addAttribute("p",product);
       return "/client/info.jsp";
   }

   @RequestMapping("/findProductByName.do")
    public String findBookByName(@RequestParam(defaultValue = "1") int pageIndex,String name,Model model){

           PageModel pageModel=new PageModel();
           pageModel.setPageIndex(pageIndex);

           int count=productService.findProductCount(name);
           pageModel.setRecordCount(count);

           List<Product> products=productService.findProductByName(name,pageModel);
           model.addAttribute("count",count);
           model.addAttribute("products",products);
           model.addAttribute("pageModel",pageModel);
           model.addAttribute("name",name);
           return "/client/product_search_list.jsp";
   }

   @RequestMapping("/addCart.do")
    public String  addCart(String id, HttpSession session,Model model){

       //list数组添加购物车
      /* List<Cart> cart= (List<Cart>) session.getAttribute("cart");
       Product product = productService.findProductById(id);
       Cart book=new Cart();
       if(cart!=null){
           for(int i=0;i<cart.size();i++){
               if(cart.get(i).getKey().getId().equals(product.getId())){
                   cart.get(i).setValue(cart.get(i).getValue()+1);
               }else{
                   book.setCount(cart.get(cart.size()-1).getCount()+1);
                   book.setKey(product);
                   book.setValue(1);
                   cart.add(book);
                   break;
               }
           }
       }else {
           book.setCount(1);
           book.setValue(1);
           book.setKey(product);
           cart=new ArrayList<>();
           cart.add(book);
       }
       session.setAttribute("cart",cart);
       model.addAttribute("p",product);
       session.setAttribute("category",product.getCategory());*/

      //map添加购物车
       Product product = productService.findProductById(id);
       Map<Product,Integer> cart= (Map<Product, Integer>) session.getAttribute("cart");
       if(cart == null){
           cart=new HashMap<Product,Integer>();
       }
       Integer count=cart.put(product,1);
       if(count != null){
           cart.put(product,count+1);
       }
       session.setAttribute("cart",cart);
       model.addAttribute("p",product);
       return "/client/info.jsp";
   }

   @RequestMapping("/changeCart.do")
    public String changeCart(String id,Integer count,HttpSession session){

       //map修改购物车
       Product product = productService.findProductById(id);
       Map<Product,Integer> cart= (Map<Product, Integer>) session.getAttribute("cart");
       if(count ==0){
           cart.remove(product);
       }else {
           cart.put(product,count);
       }
       return "/client/cart.jsp";
   }

    @RequestMapping("/showIndex.do")
    public String showIndex(Model model){

        Notice notice=productService.findRecentNotice();
        List<Product> products=productService.findHotProduct();
        model.addAttribute("notice",notice);
        model.addAttribute("products",products);
        return "/client/index.jsp";
    }
}
