package com.bookStore.admin.notice.dao;

import com.bookStore.commons.beans.Notice;

import java.util.List;
import java.util.Map;

/**
 * company: www.abc.com
 * Author: Administrator
 * Create Data: 2019/4/25
 */
public interface INoticeDao {
    List<Notice> findNotice(Map map);

    int findNoticeCount();

    Notice findNoticeById(Integer id);

    int modifyNotice(Notice notice);

    int addNotice(Notice notice);

    int removeNotice(Integer id);
}
