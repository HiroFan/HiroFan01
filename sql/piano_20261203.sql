-- ----------------------------
-- 钢琴谱平台 - 琴谱管理表结构
-- 数据库：hirofan01（MySQL）
-- ----------------------------

-- ----------------------------
-- 1、琴谱信息表
-- ----------------------------
drop table if exists piano_score;
create table piano_score (
  score_id         bigint(20)      not null auto_increment    comment '琴谱ID',
  title            varchar(100)    not null                   comment '琴谱标题',
  difficulty       char(1)         default '0'                comment '难度（0简单 1中等 2困难）',
  key_signature    varchar(20)     default 'C'                comment '调号（如 C、G、D、F#、bB）',
  time_signature   varchar(10)     default '4/4'              comment '拍号（如 4/4、3/4、6/8）',
  bpm              int(4)          default 90                 comment '速度（每分钟拍数 20-300）',
  cover_url        varchar(500)    default ''                 comment '封面图地址',
  summary          varchar(500)    default ''                 comment '简介',
  note_count       int(11)         default 0                  comment '音符数量（含休止符）',
  status           char(1)         default '0'                comment '状态（0公开 1私密）',
  create_by        varchar(64)     default ''                 comment '创建者',
  create_time      datetime                                   comment '创建时间',
  update_by        varchar(64)     default ''                 comment '更新者',
  update_time      datetime                                   comment '更新时间',
  remark           varchar(500)    default null               comment '备注',
  primary key (score_id),
  key idx_title (title),
  key idx_difficulty (difficulty)
) engine=innodb auto_increment=1 comment = '琴谱信息表';

-- ----------------------------
-- 2、琴谱音符表
-- ----------------------------
drop table if exists piano_score_note;
create table piano_score_note (
  note_id          bigint(20)      not null auto_increment    comment '音符ID',
  score_id         bigint(20)      not null                   comment '所属琴谱ID（piano_score.score_id）',
  measure_no       int(11)         default 1                  comment '小节号（从1开始）',
  beat             decimal(6,3)    default 1.000              comment '小节内起始拍位（从1开始，可含小数）',
  note_type        char(1)         default '1'                comment '类型（1音符 2休止符）',
  pitch            char(2)         default null               comment '音名（C D E F G A B），休止符为空',
  octave           tinyint(2)      default null               comment '八度（4为中央C所在八度）',
  accidental       char(1)         default null               comment '变音记号（#升 b降 n还原）',
  duration         int(4)          default 4                  comment '时值（1全 2二分 4四分 8八分 16十六分 32三十二分）',
  dotted           tinyint(2)      default 0                  comment '附点（0无 1单附点 2双附点）',
  sort_order       int(11)         default 0                  comment '同拍内排序（和弦音次序）',
  create_time      datetime                                   comment '创建时间',
  primary key (note_id),
  key idx_score_measure (score_id, measure_no, beat)
) engine=innodb auto_increment=1 comment = '琴谱音符表';
