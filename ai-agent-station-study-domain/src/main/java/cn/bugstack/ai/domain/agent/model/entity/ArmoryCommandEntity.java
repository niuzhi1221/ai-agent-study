package cn.bugstack.ai.domain.agent.model.entity;

import lombok.Data;

import java.util.List;
@Data
public class ArmoryCommandEntity {

    /**
     * 命令类型
     */
    private String commandType;

    /**
     * 命令索引（apiId、clientId、modelId）
     */
    private List<String> commandIdList;
}
