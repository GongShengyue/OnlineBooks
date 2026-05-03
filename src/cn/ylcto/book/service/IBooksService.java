package cn.ylcto.book.service;

import cn.ylcto.book.vo.Books;

import java.awt.print.Book;
import java.util.Map;

public interface IBooksService {
    /**
     * 增加图书详情
     * @param vo 表示要执行数据增加的对象
     * @return 成功返回true，失败返回false
     * @throws Exception
     */
    public boolean  insert(Books vo) throws Exception;

    /**
     * 此方法表示执行查询Admin表和item表中的全部数据
     * @return
     * @throws Exception
     */
    public Map<String,Object> findByAdminAndItem() throws Exception;

    /**
     * 定义分页接口类
     * @param column
     * @param keyWord
     * @param currentPage
     * @param lineSize
     * @return
     * @throws Exception
     */
    public Map<String,Object> listBySplit(String column,String keyWord,int currentPage,int lineSize) throws Exception;

    /**
     * 更新图书信息
     * @param vo 表示要执行更新的图书对象
     * @return 成功返回true，失败返回false
     * @throws Exception
     */
    public boolean update(Books vo) throws Exception;

    /**
     * 批量删除图书
     * @param ids 表示要删除的图书编号集合
     * @return 成功返回true，失败返回false
     * @throws Exception
     */
    public boolean remove(java.util.Set<Integer> ids) throws Exception;

    /**
     * 根据ID查询图书信息（编辑页面预处理）
     * @param id 表示图书编号
     * @return 返回包含图书信息、管理员列表、分类列表的Map
     * @throws Exception
     */
    public Map<String,Object> updatePre(Integer id) throws Exception;
}
