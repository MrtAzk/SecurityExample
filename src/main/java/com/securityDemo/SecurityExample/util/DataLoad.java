//package com.securityDemo.SecurityExample.util;
//
//import com.securityDemo.SecurityExample.dao.RoleRepo;
//import com.securityDemo.SecurityExample.dao.UserRepo;
//import com.securityDemo.SecurityExample.entities.User;
//import org.springframework.boot.ApplicationArguments;
//import org.springframework.boot.ApplicationRunner;
//import org.springframework.stereotype.Component;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Component
//public class DataLoad implements ApplicationRunner  {
//
//    private final UserRepo userRepo;
//    private final RoleRepo roleRepo;
//
//    public DataLoad(UserRepo userRepo, RoleRepo roleRepo) {
//        this.userRepo = userRepo;
//        this.roleRepo = roleRepo;
//    }
//
//    @Override
//    public void run(ApplicationArguments args) throws Exception {
//
//        Role adminRole=Role.builder().role_name("ROLE_ADMIN").build();
//        Role userRole=Role.builder().role_name("ROLE_USER").build();
//
//        roleRepo.save(adminRole);
//        roleRepo.save(userRole);
//
//        List<Role>adminRoleList=new ArrayList<>();
//        adminRoleList.add(adminRole);
//
//        User admin =User.builder().name("Mert").password("1234").roles(adminRoleList).build();
//        userRepo.save(admin);
//
//        List<Role>userRoleList=new ArrayList<>();
//        userRoleList.add(userRole);
//
//        User user =User.builder().name("MertAzko").password("12345").roles(userRoleList).build();
//        userRepo.save(user);
//
//    }
//}
