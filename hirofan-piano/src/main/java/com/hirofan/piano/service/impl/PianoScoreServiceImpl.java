package com.hirofan.piano.service.impl;

import java.util.List;
import com.hirofan.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hirofan.piano.mapper.PianoScoreMapper;
import com.hirofan.piano.domain.PianoScore;
import com.hirofan.piano.service.IPianoScoreService;

/**
 * 琴谱信息Service业务层处理
 * 
 * @author hirofan
 * @date 2026-12-03
 */
@Service
public class PianoScoreServiceImpl implements IPianoScoreService 
{
    @Autowired
    private PianoScoreMapper pianoScoreMapper;

    /**
     * 查询琴谱信息
     * 
     * @param scoreId 琴谱信息主键
     * @return 琴谱信息
     */
    @Override
    public PianoScore selectPianoScoreByScoreId(Long scoreId)
    {
        return pianoScoreMapper.selectPianoScoreByScoreId(scoreId);
    }

    /**
     * 查询琴谱信息列表
     * 
     * @param pianoScore 琴谱信息
     * @return 琴谱信息
     */
    @Override
    public List<PianoScore> selectPianoScoreList(PianoScore pianoScore)
    {
        return pianoScoreMapper.selectPianoScoreList(pianoScore);
    }

    /**
     * 新增琴谱信息
     * 
     * @param pianoScore 琴谱信息
     * @return 结果
     */
    @Override
    public int insertPianoScore(PianoScore pianoScore)
    {
        pianoScore.setCreateTime(DateUtils.getNowDate());
        return pianoScoreMapper.insertPianoScore(pianoScore);
    }

    /**
     * 修改琴谱信息
     * 
     * @param pianoScore 琴谱信息
     * @return 结果
     */
    @Override
    public int updatePianoScore(PianoScore pianoScore)
    {
        pianoScore.setUpdateTime(DateUtils.getNowDate());
        return pianoScoreMapper.updatePianoScore(pianoScore);
    }

    /**
     * 批量删除琴谱信息
     * 
     * @param scoreIds 需要删除的琴谱信息主键
     * @return 结果
     */
    @Override
    public int deletePianoScoreByScoreIds(Long[] scoreIds)
    {
        return pianoScoreMapper.deletePianoScoreByScoreIds(scoreIds);
    }

    /**
     * 删除琴谱信息信息
     * 
     * @param scoreId 琴谱信息主键
     * @return 结果
     */
    @Override
    public int deletePianoScoreByScoreId(Long scoreId)
    {
        return pianoScoreMapper.deletePianoScoreByScoreId(scoreId);
    }
}
