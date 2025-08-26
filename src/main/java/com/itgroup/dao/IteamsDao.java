package com.itgroup.dao;

import com.itgroup.bean.Iteams;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class IteamsDao extends SuperDao{
    public IteamsDao() {
    }

    public List<Iteams> selectAlliteams() {
        List<Iteams> iteams = new ArrayList<>();

        Connection conn = null ;
        PreparedStatement pstmt = null ;
        ResultSet rs = null ;
        String sql = "select * from iteams ";

        try{
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()){
                Iteams bean =new Iteams();
                bean.setIteamname(rs.getNString("name"));
                bean.setEffect(rs.getNString("effect"));
                bean.setPeriodic(rs.getNString("periodic"));

                iteams.add(bean);
            }
        }catch (Exception e){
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

        return iteams ;
    }
}
