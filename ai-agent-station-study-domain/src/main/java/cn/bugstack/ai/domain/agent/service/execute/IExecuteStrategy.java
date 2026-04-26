package cn.bugstack.ai.domain.agent.service.execute;

import cn.bugstack.ai.domain.agent.model.entity.ExecuteCommandEntity;

public interface IExecuteStrategy {
    void execute(ExecuteCommandEntity executeCommandEntity) throws Exception;
}
