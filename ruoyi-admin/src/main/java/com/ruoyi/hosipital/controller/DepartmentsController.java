package com.ruoyi.hosipital.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.service.DepartmentsService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.domain.Departments;
import com.ruoyi.service.DepartmentsService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 科室信息Controller
 *
 * @author ruoyi
 * @date 2025-07-04
 */
@RestController
@RequestMapping("/departments/departments")
public class DepartmentsController extends BaseController
{
   @Autowired
   private DepartmentsService departmentsService;

    /**
     * 查询科室信息列表
     */
    @PreAuthorize("@ss.hasPermi('departments:departments:list')")
    @GetMapping("/list")
    public TableDataInfo list(Departments departments)
    {
        startPage();
        List<Departments> list = departmentsService.selectDepartmentsList(departments);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('departments:departments:getAllDepartments')")
    @GetMapping("/getAllDepartments/{hospitalId}")
    public AjaxResult getAllDepartments(@PathVariable long hospitalId){
        System.out.println(hospitalId);
        List<Departments> list = departmentsService.getAllDepartments(hospitalId);
        return success(list);
    }
    @PreAuthorize("@ss.hasPermi('departments:departments:getAllDept')")
    @GetMapping("/getAllDept")
    public AjaxResult getAllDept(Departments departments)
    {
        return AjaxResult.success(departmentsService.selectDepartmentsList(departments));
    }

    /**
     * 导出科室信息列表
     */
    @PreAuthorize("@ss.hasPermi('departments:departments:export')")
    @Log(title = "科室信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Departments departments)
    {
        List<Departments> list = departmentsService.selectDepartmentsList(departments);
        ExcelUtil<Departments> util = new ExcelUtil<Departments>(Departments.class);
        util.exportExcel(response, list, "科室信息数据");
    }

    /**
     * 获取科室信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('departments:departments:query')")
    @GetMapping(value = "/{deptId}")
    public AjaxResult getInfo(@PathVariable("deptId") Long deptId)
    {
        return success(departmentsService.selectDepartmentsByDeptId(deptId));
    }

    /**
     * 新增科室信息
     */
    @PreAuthorize("@ss.hasPermi('departments:departments:add')")
    @Log(title = "科室信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Departments departments)
    {
        return toAjax(departmentsService.insertDepartments(departments));
    }

    /**
     * 修改科室信息
     */
    @PreAuthorize("@ss.hasPermi('departments:departments:edit')")
    @Log(title = "科室信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Departments departments)
    {
        return toAjax(departmentsService.updateDepartments(departments));
    }

    /**
     * 删除科室信息
     */
    @PreAuthorize("@ss.hasPermi('departments:departments:remove')")
    @Log(title = "科室信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{deptIds}")
    public AjaxResult remove(@PathVariable Long[] deptIds)
    {
        return toAjax(departmentsService.deleteDepartmentsByDeptIds(deptIds));
    }
}
