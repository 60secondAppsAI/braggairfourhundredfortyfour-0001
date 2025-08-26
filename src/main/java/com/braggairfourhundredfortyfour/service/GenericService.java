package com.braggairfourhundredfortyfour.service;

import com.braggairfourhundredfortyfour.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}