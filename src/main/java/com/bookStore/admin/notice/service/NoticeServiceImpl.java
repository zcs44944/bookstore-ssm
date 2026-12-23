package com.bookStore.admin.notice.service;

import com.bookStore.admin.notice.dao.INoticeDao;
import com.bookStore.commons.beans.Notice;
import com.bookStore.utils.PageModel;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/25
 */
@Service
public class NoticeServiceImpl implements INoticeService {

    @Resource
    private INoticeDao noticeDao;

    @Override
    public List<Notice> findNotice(PageModel pageModel) {

        Map map=new HashMap();
        map.put("start",pageModel.getFirstLimitParam());
        map.put("pageSize",pageModel.getPageSize());
        return noticeDao.findNotice(map);
    }

    @Override
    public int findNoticeCount() {
        return noticeDao.findNoticeCount();
    }

    @Override
    public Notice findNoticeById(Integer id) {
        return noticeDao.findNoticeById(id);
    }

    @Override
    public int modifyNotice(Notice notice) {
        return noticeDao.modifyNotice(notice);
    }

    @Override
    public int addNotice(Notice notice) {
        return noticeDao.addNotice(notice);
    }

    @Override
    public int removeNotice(Integer id) {
        return noticeDao.removeNotice(id);
    }
}
