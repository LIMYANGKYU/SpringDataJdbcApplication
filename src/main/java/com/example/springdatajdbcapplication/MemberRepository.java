package com.example.springdatajdbcapplication;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MemberRepository extends CrudRepository<Member, Long> {
    @Query ("SELECT * FROM member WHERE age >= 13 AND age <= 19")
    List<Member> findTeenAge();

    @Query ("SELECT * FROM member WHERE age >= :min AND age <= :max")
    List<Member> findByAgeRange(int min, int max);
  //  List<Member> findByName(String name);
  //  List<Member> findByEmail(String email);
  //  List<Member> findByNameContaining(String name);

    //117p
  //  List<Member> findByNameAndEmail(String name,String email);
  //  List<Member> findByNameOrEmail(String name,String email);
      //117p -2
  //  List<Member> findByAgeGreaterThan(int age);
    //List<Member> findByAgeLessThan(int age);
    //List<Member> findByAgeBetween(int min,int max);


}
