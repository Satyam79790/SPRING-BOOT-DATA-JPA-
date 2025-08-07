package com.luci.dao;

import org.springframework.data.repository.CrudRepository;

import com.luci.entity.Student;

public interface StudentRepo extends CrudRepository<Student,Integer> {

}
