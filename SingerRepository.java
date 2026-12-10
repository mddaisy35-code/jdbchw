package com.daisy.singer;

import java.sql.*;
import java.util.ArrayList;
import org.springframework.stereotype.Repository;

@Repository
public class SingerRepository {

    public Connection connect() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:postgresql://localhost:5432/demo",
            "postgres",
            "2005"
        );
    }
  


    // insert
    public String insertSinger(Singer singer) throws SQLException {

        Connection con = connect();

        PreparedStatement ps = con.prepareStatement(
            "insert into singer values (?,?,?)");

        ps.setInt(1, singer.getId());
        ps.setString(2, singer.getName());
        ps.setString(3, singer.getGenre());

        int res = ps.executeUpdate();
        con.close();

        return res > 0 ? "Singer Inserted Successfully" : "Not Inserted";
    }

    // select
    public ArrayList<Singer> viewSinger() throws SQLException {

        ArrayList<Singer> list = new ArrayList<>();

        Connection con = connect();

        PreparedStatement ps = con.prepareStatement(
            "select * from singer");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Singer singer = new Singer();

            singer.setId(rs.getInt(1));
            singer.setName(rs.getString(2));
            singer.setGenre(rs.getString(3));

            list.add(singer);
        }

        con.close();
        return list;
    }

    // update
    public String updateSinger(int id, Singer singer) throws SQLException {

        Connection con = connect();

        PreparedStatement ps = con.prepareStatement(
            "update singer set name=?, genre=? where id=?");

        ps.setString(1, singer.getName());
        ps.setString(2, singer.getGenre());
        ps.setInt(3, id);

        int res = ps.executeUpdate();
        con.close();

        return res > 0 ? "Singer Updated Successfully" : "Singer Not Found";
    }

    // delete
    public String deleteSinger(int id) throws SQLException {

        Connection con = connect();

        PreparedStatement ps = con.prepareStatement(
            "delete from singer where id=?");

        ps.setInt(1, id);

        int res = ps.executeUpdate();
        con.close();

        return res > 0 ? "Singer Deleted Successfully" : "Singer Not Found";
    }
}