package com.park.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.common.constant.UserConstants;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.domain.entity.SysDept;
import com.park.common.core.domain.entity.SysRole;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.service.TokenService;
import com.park.common.core.service.UserService;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.SysRoleEnum;
import com.park.common.enums.SysRoleTypeEnum;
import com.park.common.enums.UserStatus;
import com.park.common.exception.ServiceException;
import com.park.common.utils.SecurityUtils;
import com.park.common.utils.StringUtils;
import com.park.common.utils.spring.SpringUtils;
import com.park.system.domain.SysPost;
import com.park.system.domain.SysUserPost;
import com.park.system.domain.SysUserRole;
import com.park.system.domain.bo.SysUserBo;
import com.park.system.mapper.*;
import com.park.system.service.ISysUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 用户 业务层处理
 *
 * @author Xhao
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SysUserServiceImpl extends ServicePlusImpl<SysUserMapper, SysUser, SysUser>
    implements ISysUserService, UserService {

    private final SysRoleMapper roleMapper;
    private final SysPostMapper postMapper;
    private final SysDeptMapper deptMapper;
    private final SysUserRoleMapper userRoleMapper;
    private final SysUserPostMapper userPostMapper;
    private final SysRoleMapper sysRoleMapper;

    private final TokenService tokenService;

    @Override
    public TableDataInfo<SysUser> selectPageUserList(SysUser user, PageQuery pageQuery) {
        user.setRoleStr(StringUtils.join(user.getRoleIds(), ","));
        Page<SysUser> page = baseMapper.selectPageUserList(pageQuery.build(), user);
        return TableDataInfo.build(page);
    }

    /**
     * 根据条件分页查询用户列表
     *
     * @param user 用户信息
     * @return 用户信息集合信息
     */
    @Override
    public List<SysUser> selectUserList(SysUser user) {
        return baseMapper.selectUserList(user);
    }

    @Override
    public List<SysUser> selectUserListByRole(String roleKey) {
        return baseMapper.selectUserListByRoleKey(roleKey);
    }

    @Override
    public List<SysUser> selectUserListByRoleId(Long roleId) {
        return baseMapper.selectUserListByRoleId(roleId);
    }

    @Override
    public List<SysUser> selectUserListByCompanyId(Long companyId){
        List<SysUser> list;
        if(companyId == null || companyId.longValue() == 0){
            SysRole sysRole = sysRoleMapper.selectOne(
                Wrappers.<SysRole>query().lambda()
                    .eq(SysRole::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(SysRole::getRoleKey, SysRoleEnum.PATROL_STAFF.getCode())
            );
            list = baseMapper.selectUserListByRoleId(sysRole.getRoleId());
        }else{
            list = baseMapper.selectUserListByCompanyId(companyId);
        }
        return list;
    }

    @Override
    public List<SysUser> selectUserListByRoleType(Integer roleType) {
        return baseMapper.selectUserListByRoleType(roleType);
    }

    /**
     * 根据条件分页查询已分配用户角色列表
     *
     * @param user 用户信息
     * @return 用户信息集合信息
     */
    @Override
    public TableDataInfo<SysUser> selectAllocatedList(SysUser user, PageQuery pageQuery) {
        Page<SysUser> page = baseMapper.selectAllocatedList(pageQuery.build(), user);
        return TableDataInfo.build(page);
    }

    /**
     * 根据条件分页查询未分配用户角色列表
     *
     * @param user 用户信息
     * @return 用户信息集合信息
     */
    @Override
    public TableDataInfo<SysUser> selectUnallocatedList(SysUser user, PageQuery pageQuery) {
        Page<SysUser> page = baseMapper.selectUnallocatedList(pageQuery.build(), user);
        return TableDataInfo.build(page);
    }

    /**
     * 通过用户名查询用户
     *
     * @param userName 用户名
     * @return 用户对象信息
     */
    @Override
    public SysUser selectUserByUserName(String userName) {
        return baseMapper.selectUserByUserName(userName);
    }

    /**
     * 通过用户ID查询用户
     *
     * @param userId 用户ID
     * @return 用户对象信息
     */
    @Override
    public SysUser selectUserById(Long userId) {
        return baseMapper.selectUserById(userId);
    }

    /**
     * 查询用户所属角色组
     *
     * @param userName 用户名
     * @return 结果
     */
    @Override
    public String selectUserRoleGroup(String userName) {
        List<SysRole> list = roleMapper.selectRolesByUserName(userName);
        if (CollUtil.isEmpty(list)) {
            return StringUtils.EMPTY;
        }
        return list.stream().map(SysRole::getRoleName).collect(Collectors.joining(","));
    }

    /**
     * 查询用户所属岗位组
     *
     * @param userName 用户名
     * @return 结果
     */
    @Override
    public String selectUserPostGroup(String userName) {
        List<SysPost> list = postMapper.selectPostsByUserName(userName);
        if (CollUtil.isEmpty(list)) {
            return StringUtils.EMPTY;
        }
        return list.stream().map(SysPost::getPostName).collect(Collectors.joining(","));
    }

    /**
     * 校验用户名称是否唯一
     *
     * @param userName 用户名称
     * @return 结果
     */
    @Override
    public String checkUserNameUnique(String userName) {
        long count = count(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUserName, userName));
        if (count > 0) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 校验用户名称是否唯一
     *
     * @param user 用户信息
     * @return
     */
    @Override
    public String checkUserNameUnique(SysUser user) {
        Long userId = StringUtils.isNull(user.getUserId()) ? -1L : user.getUserId();
        long count = count(new LambdaQueryWrapper<SysUser>()
            .eq(SysUser::getUserName, user.getUserName())
            .ne(SysUser::getUserId, userId));
        if (count > 0) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 校验手机号码是否唯一
     *
     * @param user 用户信息
     * @return
     */
    @Override
    public String checkPhoneUnique(SysUser user) {
        Long userId = StringUtils.isNull(user.getUserId()) ? -1L : user.getUserId();
        long count = count(new LambdaQueryWrapper<SysUser>()
            .eq(SysUser::getPhonenumber, user.getPhonenumber())
            .ne(SysUser::getUserId, userId));
        if (count > 0) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 校验email是否唯一
     *
     * @param user 用户信息
     * @return
     */
    @Override
    public String checkEmailUnique(SysUser user) {
        Long userId = StringUtils.isNull(user.getUserId()) ? -1L : user.getUserId();
        long count = count(new LambdaQueryWrapper<SysUser>()
            .eq(SysUser::getEmail, user.getEmail())
            .ne(SysUser::getUserId, userId));
        if (count > 0) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 校验用户是否允许操作
     *
     * @param user 用户信息
     */
    @Override
    public void checkUserAllowed(SysUser user) {
        if (StringUtils.isNotNull(user.getUserId()) && user.isAdmin()) {
            throw new ServiceException("不允许操作超级管理员用户");
        }
    }

    /**
     * 校验用户是否有数据权限
     *
     * @param userId 用户id
     */
    @Override
    public void checkUserDataScope(Long userId) {
        if (!SysUser.isAdmin(SecurityUtils.getUserId())) {
            SysUser user = new SysUser();
            user.setUserId(userId);
            List<SysUser> users = SpringUtils.getAopProxy(this).selectUserList(user);
            if (StringUtils.isEmpty(users)) {
                throw new ServiceException("没有权限访问用户数据！");
            }
        }
    }

    /**
     * 新增保存用户信息
     *
     * @param user 用户信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertUser(SysUser user) {
        validRoleUserBeforeSaveOrEdit(user);
        if (UserConstants.NOT_UNIQUE.equals(checkUserNameUnique(user.getUserName()))) {
            throw new ServiceException("新增用户'" + user.getUserName() + "'失败，登录账号已存在");
        }

        // 新增用户信息
        int rows = baseMapper.insert(user);
        // 新增用户岗位关联
        insertUserPost(user);
        // 新增用户与角色管理
        insertUserRole(user);
        return rows;
    }

    /**
     * 新增编辑用户前校验角色
     *
     * @param user
     */
    private void validRoleUserBeforeSaveOrEdit(SysUser user) {
        // 判断重复数据
        if (StringUtils.isNotEmpty(user.getPhonenumber())
            && UserConstants.NOT_UNIQUE.equals(checkPhoneUnique(user))) {
            throw new ServiceException("新增用户'" + user.getUserName() + "'失败，手机号码已存在");
        }
        //判断是否同时填企业数据
        if ((StringUtils.isNotEmpty(user.getCompanyId()) && StringUtils.isEmpty(user.getCompanyUserType()))
            || (StringUtils.isNotEmpty(user.getCompanyUserType()) && StringUtils.isEmpty(user.getCompanyId()))) {
            throw new ServiceException("企业名称和企业用户类型需要同时填写");
        }
        //判断同一个企业下是否已经存在环保负责人
        if (StringUtils.isNotEmpty(user.getCompanyId()) && UserConstants.COMPANY_USER_MANAGER.equals(user.getCompanyUserType())) {
            long count = count(new LambdaQueryWrapper<SysUser>()
                    .eq(SysUser::getCompanyId, user.getCompanyId())
                    .eq(SysUser::getCompanyUserType, user.getCompanyUserType())
                    .eq(SysUser::getDelFlag, DelFlagEnum.OK.getCode())
                    .ne(StringUtils.isNotEmpty(user.getUserId()), SysUser::getUserId, user.getUserId()));
            if (count > 0) {
                throw new ServiceException("该企业下已存在环保负责人");
            }
        }

        // 判断角色
        if (user.getRoleIds() != null && user.getRoleIds().length > 0) {
//            if (user.getRoleIds().length > 1) {
//                throw new ServiceException("用户只能存在一个角色");
//            }
            for (Long roleId : user.getRoleIds()) {
                SysRole sysRole = roleMapper.selectById(roleId);
                if (SysRoleEnum.ADMIN.getCode().equals(sysRole.getRoleKey())) {
                    throw new ServiceException("无权新增超级管理员角色");
                }
                if (SysRoleTypeEnum.PARK_MANAGER.getCode().equals(sysRole.getRoleType())) {
                    List<SysUser> sysUserList = baseMapper.selectUserListByRoleKey(sysRole.getRoleKey());
                    if (CollectionUtil.isEmpty(sysUserList)) {
                        return;
                    }
                    if (user.getUserId() == null) {
                        throw new ServiceException("园区管理员角色下已有用户");
                    }
                    if (user.getUserId() != null && !user.getUserId().equals(sysUserList.get(0).getUserId())) {
                        throw new ServiceException("园区管理员角色下已有用户");
                    }
                }
            }
        }
    }

    /**
     * 注册用户信息
     *
     * @param user 用户信息
     * @return 结果
     */
    @Override
    public boolean registerUser(SysUser user) {
        return baseMapper.insert(user) > 0;
    }

    /**
     * 修改保存用户信息
     *
     * @param user 用户信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateUser(SysUser user) {
        validRoleUserBeforeSaveOrEdit(user);

        Long userId = user.getUserId();
        // 删除用户与角色关联
        userRoleMapper.delete(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId, userId));
        // 新增用户与角色管理
        insertUserRole(user);
        // 删除用户与岗位关联
        userPostMapper.delete(new LambdaQueryWrapper<SysUserPost>().eq(SysUserPost::getUserId, userId));
        // 新增用户与岗位管理
        insertUserPost(user);
        return baseMapper.updateById(user);
    }

    /**
     * 用户授权角色
     *
     * @param userId  用户ID
     * @param roleIds 角色组
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void insertUserAuth(Long userId, Long[] roleIds) {
        userRoleMapper.delete(new LambdaQueryWrapper<SysUserRole>()
            .eq(SysUserRole::getUserId, userId));
        insertUserRole(userId, roleIds);
    }

    /**
     * 修改用户状态
     *
     * @param user 用户信息
     * @return 结果
     */
    @Override
    public int updateUserStatus(SysUser user) {
        if (user.getUserId().equals(SecurityUtils.getLoginUser().getUserId())) {
            throw new ServiceException("无法操作当前用户");
        }

        if (UserStatus.OK.getCode().equals(user.getStatus())) {
            //判断角色状态
            List<SysUserRole> roleList = userRoleMapper.selectList(
                Wrappers.<SysUserRole>query().lambda()
                    .eq(SysUserRole::getUserId, user.getUserId())
            );
            if (CollectionUtil.isNotEmpty(roleList)) {
                roleList.forEach(role -> {
                    SysRole sysRole = roleMapper.selectById(role.getRoleId());
                    if (sysRole == null || !UserStatus.OK.getCode().equals(sysRole.getStatus())) {
                        throw new ServiceException("该用户所属角色被禁用");
                    }
                });
            }
        }

        if (!UserStatus.OK.getCode().equals(user.getStatus())) {
            //删除用户身份信息
            tokenService.delUserToken(user.getUserId());
        }
        return baseMapper.updateById(user);
    }

    /**
     * 修改用户基本信息
     *
     * @param user 用户信息
     * @return 结果
     */
    @Override
    public int updateUserProfile(SysUser user) {
        return baseMapper.updateById(user);
    }

    /**
     * 修改用户头像
     *
     * @param userName 用户名
     * @param avatar   头像地址
     * @return 结果
     */
    @Override
    public boolean updateUserAvatar(String userName, String avatar) {
        return baseMapper.update(null,
            new LambdaUpdateWrapper<SysUser>()
                .set(SysUser::getAvatar, avatar)
                .eq(SysUser::getUserName, userName)) > 0;
    }

    /**
     * 重置用户密码
     *
     * @param user 用户信息
     * @return 结果
     */
    @Override
    public int resetPwd(SysUser user) {
        //删除用户身份信息
        tokenService.delUserToken(user.getUserId());
        return baseMapper.updateById(user);
    }

    /**
     * 重置用户密码
     *
     * @param userName 用户名
     * @param password 密码
     * @return 结果
     */
    @Override
    public int resetUserPwd(String userName, String password) {
        return baseMapper.update(null,
            new LambdaUpdateWrapper<SysUser>()
                .set(SysUser::getPassword, password)
                .eq(SysUser::getUserName, userName));
    }

    /**
     * 新增用户角色信息
     *
     * @param user 用户对象
     */
    public void insertUserRole(SysUser user) {
        Long[] roles = user.getRoleIds();
        if (StringUtils.isNotNull(roles)) {
            // 新增用户与角色管理
            List<SysUserRole> list = new ArrayList<SysUserRole>();
            for (Long roleId : roles) {
                SysUserRole ur = new SysUserRole();
                ur.setUserId(user.getUserId());
                ur.setRoleId(roleId);
                list.add(ur);
            }
            if (list.size() > 0) {
                userRoleMapper.insertAll(list);
            }
        }
    }

    /**
     * 新增用户岗位信息
     *
     * @param user 用户对象
     */
    public void insertUserPost(SysUser user) {
        Long[] posts = user.getPostIds();
        if (StringUtils.isNotNull(posts)) {
            // 新增用户与岗位管理
            List<SysUserPost> list = new ArrayList<SysUserPost>();
            for (Long postId : posts) {
                SysUserPost up = new SysUserPost();
                up.setUserId(user.getUserId());
                up.setPostId(postId);
                list.add(up);
            }
            if (list.size() > 0) {
                userPostMapper.insertAll(list);
            }
        }
    }

    /**
     * 新增用户角色信息
     *
     * @param userId  用户ID
     * @param roleIds 角色组
     */
    public void insertUserRole(Long userId, Long[] roleIds) {
        if (StringUtils.isNotNull(roleIds)) {
            // 新增用户与角色管理
            List<SysUserRole> list = new ArrayList<SysUserRole>();
            for (Long roleId : roleIds) {
                SysUserRole ur = new SysUserRole();
                ur.setUserId(userId);
                ur.setRoleId(roleId);
                list.add(ur);
            }
            if (list.size() > 0) {
                userRoleMapper.insertAll(list);
            }
        }
    }

    /**
     * 通过用户ID删除用户
     *
     * @param userId 用户ID
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteUserById(Long userId) {
        SysUser sysUser = baseMapper.selectUserById(userId);
        if (sysUser == null) {
            throw new ServiceException("用户不存在");
        }

        //判断用户是否为部门管理员
        List<SysDept> deptList = deptMapper.selectList(
            Wrappers.<SysDept>query().lambda()
                .eq(SysDept::getLeader, sysUser.getUserName())
        );
        if (CollectionUtil.isNotEmpty(deptList)) {
            throw new ServiceException("该用户为" + deptList.get(0).getDeptName() + "负责人，无法删除");
        }

        // 删除用户与角色关联
        userRoleMapper.delete(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId, userId));
        // 删除用户与岗位表
        userPostMapper.delete(new LambdaQueryWrapper<SysUserPost>().eq(SysUserPost::getUserId, userId));
        //删除用户身份信息
        tokenService.delUserToken(userId);

        return baseMapper.deleteById(userId);
    }

    /**
     * 批量删除用户信息
     *
     * @param userIds 需要删除的用户ID
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteUserByIds(Long[] userIds) {
        for (Long userId : userIds) {
            deleteUserById(userId);
        }
        return 1;
    }

    @Override
    public List<SysUser> getLeaders(Long alarmId) {
        return baseMapper.getLeaders(alarmId);
    }

    @Override
    public List<SysUser> getDeptUsers(Long deptId) {
        return baseMapper.selectList(Wrappers.<SysUser>query().lambda()
            .eq(SysUser::getDeptId, deptId)
            .eq(SysUser::getDelFlag, DelFlagEnum.OK.getCode()));
    }

}
