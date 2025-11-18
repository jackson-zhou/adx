package com.dezhong.adx.admin.controller.module.account;



import com.dezhong.adx.admin.controller.bean.req.account.permission.*;
import com.dezhong.adx.admin.controller.bean.res.account.permission.MenuListRes;
import com.dezhong.adx.admin.controller.bean.res.account.permission.RoleManageListRes;
import com.dezhong.adx.admin.dao.entity.SysMenu;
import com.dezhong.adx.admin.dao.entity.SysRole;
import com.dezhong.adx.admin.service.wrapper.account.SysMenuService;
import com.dezhong.adx.admin.service.wrapper.account.SysRoleService;
import com.dezhong.adx.admin.service.wrapper.account.SysUserRoleService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import java.util.List;


/**
 * 用户和角色关联表(SysUserRole)表控制层
 *
 * @author Szl
 * @since 2021-12-01 17:47:00
 */
@RestController
@RequestMapping("sysUserRole")
public class SysUserRoleController {
    /**
     * 服务对象
     */
    @Resource
    private SysUserRoleService sysUserRoleService;

    @Resource
    private SysMenuService sysMenuService;


    @Resource
    private SysRoleService sysRoleService;


    @GetMapping(value = "/list")
    @ApiOperation(value = "角色列表", httpMethod = "GET")
    public R<List<SysRole>> list() {
        return R.ok(sysRoleService.list());
    }




    @GetMapping(value = "/manage/list")
    @ApiOperation(value = "角色管理列表", httpMethod = "GET")
    public R<List<RoleManageListRes>> roleManagementList() {
        return R.ok(sysUserRoleService.roleManagementList());
    }


    @PutMapping(value = "/update/status")
    @ApiOperation(value = "修改角色状态", httpMethod = "PUT")
    public R<Object> updateStatus(@RequestBody UpdateRoleStatusReq req) {
        sysRoleService.updateStatus(req);
        return R.ok();
    }



    @PostMapping(value = "/add")
    @ApiOperation(value = "添加角色信息", httpMethod = "POST")
    public R<Object> addRoleInfo(@RequestBody AddRoleReq req){
        sysRoleService.addRoleInfo(req);
        return R.ok();
    }




    @GetMapping(value = "/menu/list")
    @ApiOperation(value = "获取菜单列表", httpMethod = "GET")
    public R<List<MenuListRes>> menuList() {
        List<MenuListRes> sysMenus = sysMenuService.selectMenuTree(null);
        return R.ok(sysMenus);
    }

    @GetMapping(value = "role/menu//list")
    @ApiOperation(value = "获取某个角色的菜单列表", httpMethod = "GET")
    public R<List<MenuListRes>> menuList(Integer roleId) {
        List<MenuListRes> sysMenus = sysMenuService.selectMenuTree(roleId);
        return R.ok(sysMenus);
    }


    @PutMapping(value = "/update")
    @ApiOperation(value = "修改角色信息", httpMethod = "PUT")
    public R<Object> updateRole(@RequestBody UpdateRoleReq req) {
        sysUserRoleService.updateRole(req);
        return R.ok();
    }






}

