package com.daisy.singer;

import java.sql.SQLException;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SingerService {

    @Autowired
    SingerRepository repo;

    // insert
    public String insertSinger(Singer singer) throws SQLException {
        return repo.insertSinger(singer);
    }

    // select
    public ArrayList<Singer> viewSinger() throws SQLException {
        return repo.viewSinger();
    }

    // update
    public String updateSinger(int id, Singer singer) throws SQLException {
        return repo.updateSinger(id, singer);
    }

    // delete
    public String deleteSinger(int id) throws SQLException {
        return repo.deleteSinger(id);
    }
}