package com.hirofan.piano.controller;

import com.hirofan.common.annotation.Log;
import com.hirofan.common.core.controller.BaseController;
import com.hirofan.common.core.domain.AjaxResult;
import com.hirofan.common.core.page.TableDataInfo;
import com.hirofan.common.enums.BusinessType;
import com.hirofan.common.utils.poi.ExcelUtil;
import com.hirofan.piano.domain.PianoScore;
import com.hirofan.piano.service.IPianoScoreService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 琴谱信息Controller
 * 
 * @author hirofan
 * @date 2026-12-03
 */
@RestController
@RequestMapping("/piano/score")
public class PianoScoreController extends BaseController
{
    @Autowired
    private IPianoScoreService pianoScoreService;

    /**
     * 查询琴谱信息列表
     */
    @PreAuthorize("@ss.hasPermi('piano:score:list')")
    @GetMapping("/list")
    public TableDataInfo list(PianoScore pianoScore)
    {
        startPage();
        List<PianoScore> list = pianoScoreService.selectPianoScoreList(pianoScore);
        return getDataTable(list);
    }

    /**
     * 导出琴谱信息列表
     */
    @PreAuthorize("@ss.hasPermi('piano:score:export')")
    @Log(title = "琴谱信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PianoScore pianoScore)
    {
        List<PianoScore> list = pianoScoreService.selectPianoScoreList(pianoScore);
        ExcelUtil<PianoScore> util = new ExcelUtil<PianoScore>(PianoScore.class);
        util.exportExcel(response, list, "琴谱信息数据");
    }

    /**
     * 获取琴谱信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('piano:score:query')")
    @GetMapping(value = "/{scoreId}")
    public AjaxResult getInfo(@PathVariable("scoreId") Long scoreId)
    {
        return success(pianoScoreService.selectPianoScoreByScoreId(scoreId));
    }

    /**
     * 新增琴谱信息
     */
    @PreAuthorize("@ss.hasPermi('piano:score:add')")
    @Log(title = "琴谱信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PianoScore pianoScore)
    {
        return toAjax(pianoScoreService.insertPianoScore(pianoScore));
    }

    /**
     * 修改琴谱信息
     */
    @PreAuthorize("@ss.hasPermi('piano:score:edit')")
    @Log(title = "琴谱信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PianoScore pianoScore)
    {
        return toAjax(pianoScoreService.updatePianoScore(pianoScore));
    }

    /**
     * 删除琴谱信息
     */
    @PreAuthorize("@ss.hasPermi('piano:score:remove')")
    @Log(title = "琴谱信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{scoreIds}")
    public AjaxResult remove(@PathVariable Long[] scoreIds)
    {
        return toAjax(pianoScoreService.deletePianoScoreByScoreIds(scoreIds));
    }
}
