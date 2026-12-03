package com.hirofan.piano.mapper;

import java.util.List;
import com.hirofan.piano.domain.PianoScore;

/**
 * 琴谱信息Mapper接口
 * 
 * @author hirofan
 * @date 2026-12-03
 */
public interface PianoScoreMapper 
{
    /**
     * 查询琴谱信息
     * 
     * @param scoreId 琴谱信息主键
     * @return 琴谱信息
     */
    public PianoScore selectPianoScoreByScoreId(Long scoreId);

    /**
     * 查询琴谱信息列表
     * 
     * @param pianoScore 琴谱信息
     * @return 琴谱信息集合
     */
    public List<PianoScore> selectPianoScoreList(PianoScore pianoScore);

    /**
     * 新增琴谱信息
     * 
     * @param pianoScore 琴谱信息
     * @return 结果
     */
    public int insertPianoScore(PianoScore pianoScore);

    /**
     * 修改琴谱信息
     * 
     * @param pianoScore 琴谱信息
     * @return 结果
     */
    public int updatePianoScore(PianoScore pianoScore);

    /**
     * 删除琴谱信息
     * 
     * @param scoreId 琴谱信息主键
     * @return 结果
     */
    public int deletePianoScoreByScoreId(Long scoreId);

    /**
     * 批量删除琴谱信息
     * 
     * @param scoreIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePianoScoreByScoreIds(Long[] scoreIds);
}
