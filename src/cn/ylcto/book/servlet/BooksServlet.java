package cn.ylcto.book.servlet;

import cn.ylcto.book.factory.ServiceFactory;
import cn.ylcto.book.vo.Admin;
import cn.ylcto.book.vo.Books;
import cn.ylcto.book.vo.Item;
import cn.ylcto.util.validate.ValidateUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@WebServlet(name = "booksServlet",urlPatterns = "/pages/back/books/BooksServlet/*")
public class BooksServlet extends HttpServlet {
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = "/pages/errors.jsp"; // 定义错误页面
        String status = request.getRequestURI().substring(request.getRequestURI().lastIndexOf("/")+1);
        if(status != null){
            if ("insertPro".equals(status)){
                path = this.insertPro(request);
            }else if("insert".equals(status)){
                System.out.println(path);
                path = this.insert(request,response);
            }else if("listSplit".equals(status)){
                path = this.listSplit(request,response);
            }else if("updatePro".equals(status)){
                path = this.updatePro(request);
            }else if("update".equals(status)){
                path = this.update(request,response);
            }else if("remove".equals(status)){
                path = this.remove(request,response);
            }
        }
        request.getRequestDispatcher(path).forward(request,response);
    }

    public String listSplit(HttpServletRequest request, HttpServletResponse response) {
        int currentPage = 1;
        int lineSize = 1;
        try {
            currentPage = Integer.parseInt(request.getParameter("cp"));
        }catch (Exception e){}
        try {
            lineSize = Integer.parseInt(request.getParameter("ls"));
        }catch (Exception e){}
        String keyWord = request.getParameter("kw");
        String column = request.getParameter("col");
        if(keyWord == null){
            keyWord = "";
        }
        if (column == null){
            column = "name";
        }

       try {
            Map<String,Object> map = ServiceFactory.getIBooksServiceInstance().listBySplit(column,keyWord,currentPage,lineSize);
            request.setAttribute("allBooks",map.get("allBooks"));
            request.setAttribute("allRecorders",map.get("allCounts"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        request.setAttribute("url","/pages/back/books/BooksServlet/listSplit");
        request.setAttribute("currentPage",currentPage);
        request.setAttribute("lineSize",lineSize);
        return "/pages/back/books/books_list.jsp";
    }

    public  String insert(HttpServletRequest request, HttpServletResponse response) {
        // msg url ;
        String msg = "";
        String url = "";
        // 取得页面中的数据
        String name = request.getParameter("name");
        String aid = request.getParameter("aid");
        Integer iid = Integer.parseInt(request.getParameter("iid"));
        String note = request.getParameter("note");
        // 判断数据是否为空
        if(ValidateUtils.validateEmpty(name) && ValidateUtils.validateEmpty(aid)
                && ValidateUtils.validateEmpty(note) ){
            Books vo = new Books();
            vo.setName(name);
            Admin admin = new Admin();
            admin.setAid(aid);
            vo.setAdmin(admin);
            Item item = new Item();
            item.setIid(iid);
            vo.setItem(item);
            vo.setCredate(new Date());
            vo.setStatus(1); // 1表示上架 0表示下架操作
            vo.setNote(note);
            try {
                if (ServiceFactory.getIBooksServiceInstance().insert(vo)){
                    msg = "数据已经增加成功！";
                    url = "/pages/back/books/BooksServlet/insertPro";
                }else{
                    msg = "你输入的信息有误，请重新输入";
                    url = "/pages/back/books/BooksServlet/insertPro";
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }else{
            msg = "你输入的内容为空，请重新输入";
            url = "/pages/back/books/BooksServlet/insertPro";
        }
        request.setAttribute("msg",msg);
        request.setAttribute("url",url);
        return "/pages/forward.jsp";
    }

    public String insertPro(HttpServletRequest request)  {
        Map<String,Object> map = null;
        try {
            map = ServiceFactory.getIBooksServiceInstance().findByAdminAndItem();
        } catch (Exception e) {
            e.printStackTrace();
        }
        request.setAttribute("allItems",map.get("allItems"));
        request.setAttribute("allAdmins",map.get("allAdmins"));
        return "/pages/back/books/books_insert.jsp";
    }

    public String updatePro(HttpServletRequest request)  {
        String msg = "";
        String url = "";
        Integer bid = null;
        try {
            bid = Integer.parseInt(request.getParameter("bid"));
        }catch (Exception e){}
        if(bid != null){
            try {
                Map<String,Object> map = ServiceFactory.getIBooksServiceInstance().updatePre(bid);
                request.setAttribute("books",map.get("books"));
                request.setAttribute("allItems",map.get("allItems"));
                request.setAttribute("allAdmins",map.get("allAdmins"));
                return "/pages/back/books/books_update.jsp";
            } catch (Exception e) {
                e.printStackTrace();
                msg = "获取图书信息失败！";
                url = "/pages/back/books/BooksServlet/listSplit";
            }
        }else{
            msg = "参数错误！";
            url = "/pages/back/books/BooksServlet/listSplit";
        }
        request.setAttribute("msg",msg);
        request.setAttribute("url",url);
        return "/pages/forward.jsp";
    }

    public String update(HttpServletRequest request, HttpServletResponse response) {
        String msg = "";
        String url = "";
        Integer bid = null;
        try {
            bid = Integer.parseInt(request.getParameter("bid"));
        }catch (Exception e){}
        String name = request.getParameter("name");
        String aid = request.getParameter("aid");
        Integer iid = null;
        try {
            iid = Integer.parseInt(request.getParameter("iid"));
        }catch (Exception e){}
        Integer status = null;
        try {
            status = Integer.parseInt(request.getParameter("status"));
        }catch (Exception e){}
        String note = request.getParameter("note");

        if(bid != null && ValidateUtils.validateEmpty(name) && ValidateUtils.validateEmpty(aid)
                && iid != null && status != null && ValidateUtils.validateEmpty(note)){
            Books vo = new Books();
            vo.setBid(bid);
            vo.setName(name);
            Admin admin = new Admin();
            admin.setAid(aid);
            vo.setAdmin(admin);
            Item item = new Item();
            item.setIid(iid);
            vo.setItem(item);
            vo.setStatus(status);
            vo.setNote(note);
            try {
                if (ServiceFactory.getIBooksServiceInstance().update(vo)){
                    msg = "数据更新成功！";
                    url = "/pages/back/books/BooksServlet/listSplit";
                }else{
                    msg = "数据更新失败，请重新输入";
                    url = "/pages/back/books/BooksServlet/updatePro?bid="+bid;
                }
            } catch (Exception e) {
                e.printStackTrace();
                msg = "更新操作出现异常！";
                url = "/pages/back/books/BooksServlet/listSplit";
            }
        }else{
            msg = "你输入的内容为空，请重新输入";
            if(bid != null){
                url = "/pages/back/books/BooksServlet/updatePro?bid="+bid;
            }else{
                url = "/pages/back/books/BooksServlet/listSplit";
            }
        }
        request.setAttribute("msg",msg);
        request.setAttribute("url",url);
        return "/pages/forward.jsp";
    }

    public String remove(HttpServletRequest request, HttpServletResponse response) {
        String msg = "";
        String url = "";
        String ids = request.getParameter("ids");
        if(ValidateUtils.validateEmpty(ids)){
            Set<Integer> set = new HashSet<Integer>();
            String result[] = ids.split(",");
            for(int x=0;x<result.length;x++){
                try {
                    set.add(Integer.parseInt(result[x]));
                }catch (Exception e){}
            }
            try {
                if (ServiceFactory.getIBooksServiceInstance().remove(set)){
                    msg = "数据删除成功！";
                }else{
                    msg = "数据删除失败！";
                }
            } catch (Exception e) {
                e.printStackTrace();
                msg = "删除操作出现异常！";
            }
        }else{
            msg = "请选择要删除的数据！";
        }
        url = "/pages/back/books/BooksServlet/listSplit";
        request.setAttribute("msg",msg);
        request.setAttribute("url",url);
        return "/pages/forward.jsp";
    }
}
