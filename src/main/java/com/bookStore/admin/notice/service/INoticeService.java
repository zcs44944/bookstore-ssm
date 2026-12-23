package com.bookStore.admin.notice.service;

import com.bookStore.commons.beans.Notice;
import com.bookStore.utils.PageModel;

import java.util.List;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/25
 */
public interface INoticeService {
    List<Notice> findNotice(PageModel pageModel);

    int findNoticeCount();

    Notice findNoticeById(Integer id);

    int modifyNotice(Notice notice);

    int addNotice(Notice notice);

    int removeNotice(Integer id);
}
