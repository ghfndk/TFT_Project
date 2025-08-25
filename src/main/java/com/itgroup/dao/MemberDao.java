package com.itgroup.dao;

import com.itgroup.bean.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MemberDao extends SuperDao{
    public List<Member> selectAll() {
        List<Member> members = new ArrayList<Member>();
        Connection conn = null ;
        PreparedStatement pstmt = null ;
        ResultSet rs = null;

        String sql ="select * from members order by name asc";

        try{
            conn = super.getConnection() ;
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()){
                Member bean = new Member();

                bean.setId(rs.getString("id"));
                bean.setName(rs.getString("name"));

                members.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            try {
                if(rs != null){rs.close();}
                if(pstmt != null){pstmt.close();}
                if(conn != null){conn.close();}
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return members ;
    }

    public Member getMemberOne(String findid) {

        Connection conn = null ;
        PreparedStatement pstmt = null ;
        ResultSet rs = null ;
        Member bean = null ;

        String sql ="select * from members where id = ? ";

        try {
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);

            pstmt.setString(1,findid);
            rs = pstmt.executeQuery();

            if(rs.next()){
                bean = new Member();
                bean.setId(rs.getString("id"));
                bean.setName(rs.getString("name"));
                bean.setPrice(rs.getInt("price"));
                bean.setRolegroup(rs.getNString("rolegroup"));
                bean.setDps(rs.getInt("dps"));
                bean.setHip(rs.getInt("hip"));
                bean.setSkill(rs.getString("skill"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            try {
                if (rs != null){rs.close();};
                if (pstmt != null){pstmt.close();};
                if (conn != null){conn.close();};
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return bean ;
    }

    public List<Member> characterPrice() {
        List<Member> members = new ArrayList<>();
        Connection conn = null ;
        PreparedStatement pstmt = null ;
        ResultSet rs = null ;

        String sql ="select * from members order by price asc";

        try{
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()){
                Member bean = new Member();

                bean.setPrice(rs.getInt("price"));
                bean.setName(rs.getString("name"));


                members.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }finally {
         try {
             if(rs != null){rs.close();}
             if(pstmt != null){pstmt.close();}
             if(conn != null){conn.close();}
         } catch (Exception e) {
             e.printStackTrace();
         }
        }
        return  members ;
    }

    public int insertDate(Member bean) {

        int cnt = -1 ;

        String sql ="insert into members(id, name, price, rolegroup, dps, hip ,skill)";
        sql +="values(?,?,?,?,?,?,?)";

        Connection conn = null ;
        PreparedStatement pstmt = null ;
        try {
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, bean.getId());
            pstmt.setString(2, bean.getName());
            pstmt.setInt(3,bean.getPrice());
            pstmt.setString(4, bean.getRolegroup());
            pstmt.setInt(5,bean.getDps());
            pstmt.setInt(6,bean.getHip());
            pstmt.setString(7, bean.getSkill());;

            cnt = pstmt.executeUpdate();
            conn.commit();

        } catch (Exception e) {
            e.printStackTrace();
            try{
                conn.rollback();
            }catch (Exception ex){
                e.printStackTrace();
            }
        }finally {
            try {
                if(pstmt != null){pstmt.close();}
                if(conn != null){pstmt.close();}
            }catch (Exception e){
                e.printStackTrace();
            }

        }
        return  cnt ;

    }

    public int deletData(String id) {
        int cnt = -1 ;
        String sql ="delete from members where id = ? ";

        Connection conn = null;
        PreparedStatement pstmt = null ;

        try{
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1,id);

            cnt = pstmt.executeUpdate();

            conn.commit();

        } catch (Exception e) {
            e.printStackTrace();
            try {
                conn.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }finally {
            try {
                if(pstmt != null){pstmt.close();}
                if(conn != null){conn.close();}
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return cnt ;
    }


    public int updateDate(Member bean) {
        int cnt = -1 ;

        String sql = "update members set name= ?, price = ?, rolegroup= ?, dps= ?, hip= ?,skill= ?";
        sql += "where id =? ";

        Connection conn = null ;
        PreparedStatement pstmt = null ;

        try{
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, bean.getName());
            pstmt.setInt(2,bean.getPrice());
            pstmt.setString(3, bean.getRolegroup());
            pstmt.setInt(4,bean.getDps());
            pstmt.setInt(5,bean.getHip());
            pstmt.setString(6, bean.getSkill());
            pstmt.setString(7, bean.getId());

            cnt = pstmt.executeUpdate();
            conn.commit();
        } catch (Exception e) {
            e.printStackTrace();
            try {
                conn.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }finally {
            try {
                if(pstmt != null){pstmt.close();}
               if (conn != null){conn.close();}
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return  cnt ;
    }
}
