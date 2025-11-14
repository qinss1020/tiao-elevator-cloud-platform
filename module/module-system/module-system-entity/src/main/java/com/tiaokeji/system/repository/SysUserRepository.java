package com.tiaokeji.system.repository;

import com.tiaokeji.common.jpa.repository.BaseRepository;
import com.tiaokeji.system.entity.SysUser;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 系统用户 Repository
 */
@Repository
public interface SysUserRepository extends BaseRepository<SysUser, Long> {


    /**
     * 根据用户名查询用户信息
     * @param username 用户名
     * @return 返回用户信息
     */
    Optional<SysUser> querySysUserByUsernameNotLike(String username);


    /**
     * 根据手机号查找用户信息
     * @param phone 角色ID
     * @return 返回用户列表
     */
    Optional<SysUser> querySysUserByPhoneNumber(String phone);


    /**
     * 根据用户名或手机号查找用户信息
     * @param usernameOrPhone 用户名或手机号
     * @return 返回用户信息
     */
    @Query("SELECT u FROM SysUser u WHERE u.username = :input OR u.phoneNumber = :input")
    Optional<SysUser> findByUsernameOrPhoneNumber(@Param("input") String usernameOrPhone);

}
