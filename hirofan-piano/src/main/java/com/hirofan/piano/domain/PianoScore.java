package com.hirofan.piano.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.hirofan.common.annotation.Excel;
import com.hirofan.common.core.domain.BaseEntity;

/**
 * 琴谱信息对象 piano_score
 * 
 * @author hirofan
 * @date 2026-12-03
 */
public class PianoScore extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 琴谱ID */
    @Excel(name = "琴谱ID")
    private Long scoreId;

    /** 琴谱标题 */
    @Excel(name = "琴谱标题")
    private String title;

    /** 难度 */
    @Excel(name = "难度")
    private Integer difficulty;

    /** 调号（如 C、G、D、F#、bB） */
    private String keySignature;

    /** 拍号（如 4/4、3/4、6/8） */
    private String timeSignature;

    /** 速度（每分钟拍数 20-300） */
    private Long bpm;

    /** 封面图地址 */
    @Excel(name = "封面图地址")
    private String coverUrl;

    /** 简介 */
    @Excel(name = "简介")
    private String summary;

    /** 音符数量（含休止符） */
    private Long noteCount;

    /** 状态 */
    @Excel(name = "状态")
    private Integer status;

    public void setScoreId(Long scoreId) 
    {
        this.scoreId = scoreId;
    }

    public Long getScoreId() 
    {
        return scoreId;
    }

    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }

    public void setDifficulty(Integer difficulty) 
    {
        this.difficulty = difficulty;
    }

    public Integer getDifficulty() 
    {
        return difficulty;
    }

    public void setKeySignature(String keySignature) 
    {
        this.keySignature = keySignature;
    }

    public String getKeySignature() 
    {
        return keySignature;
    }

    public void setTimeSignature(String timeSignature) 
    {
        this.timeSignature = timeSignature;
    }

    public String getTimeSignature() 
    {
        return timeSignature;
    }

    public void setBpm(Long bpm) 
    {
        this.bpm = bpm;
    }

    public Long getBpm() 
    {
        return bpm;
    }

    public void setCoverUrl(String coverUrl) 
    {
        this.coverUrl = coverUrl;
    }

    public String getCoverUrl() 
    {
        return coverUrl;
    }

    public void setSummary(String summary) 
    {
        this.summary = summary;
    }

    public String getSummary() 
    {
        return summary;
    }

    public void setNoteCount(Long noteCount) 
    {
        this.noteCount = noteCount;
    }

    public Long getNoteCount() 
    {
        return noteCount;
    }

    public void setStatus(Integer status) 
    {
        this.status = status;
    }

    public Integer getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("scoreId", getScoreId())
            .append("title", getTitle())
            .append("difficulty", getDifficulty())
            .append("keySignature", getKeySignature())
            .append("timeSignature", getTimeSignature())
            .append("bpm", getBpm())
            .append("coverUrl", getCoverUrl())
            .append("summary", getSummary())
            .append("noteCount", getNoteCount())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
