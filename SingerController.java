package com.daisy.singer;

import java.sql.SQLException;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/singer")
public class SingerController {

    @Autowired
    SingerService service;

    // select
    @GetMapping("/view")
    public ArrayList<Singer> viewSinger() throws SQLException {
        return service.viewSinger();
    }

    // insert
    @PostMapping("/add")
    public String insertSinger(@RequestBody Singer singer) throws SQLException {
        return service.insertSinger(singer);
    }

    // update
    @PutMapping("/update/{id}")
    public String updateSinger(@PathVariable int id,
                               @RequestBody Singer singer) throws SQLException {
        return service.updateSinger(id, singer);
    }

    // delete
    @DeleteMapping("/delete/{id}")
    public String deleteSinger(@PathVariable int id) throws SQLException {
        return service.deleteSinger(id);
    }
}