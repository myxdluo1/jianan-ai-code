package com.jianan.service;

import com.jianan.model.dto.app.AppAddRequest;
import com.jianan.model.dto.app.AppQueryRequest;
import com.jianan.model.dto.chathistory.ChatHistoryQueryRequest;
import com.jianan.model.entity.User;
import com.jianan.model.vo.AppVO;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.service.IService;
import com.jianan.model.entity.App;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 应用 服务层。
 *
 * @author jianan
 * @since 2026-03-29
 */
public interface AppService extends IService<App> {

    void generateAppScreenshotAsync(Long appId, String appUrl);

    AppVO getAppVO(App app);

    QueryWrapper getQueryWrapper(AppQueryRequest appQueryRequest);

    List<AppVO> getAppVOList(List<App> appList);

    Flux<String> chatToGenCode(Long appId, String message, User loginUser);

/**
 * 部署应用程序的方法
 *
 * @param appId 要部署的应用程序的ID
 * @param loginUser 执行部署操作的用户信息
 * @return 部署操作的结果，通常为成功/失败的提示信息
 */
    String deployApp(Long appId, User loginUser);


    Long createApp(AppAddRequest appAddRequest, User loginUser);
}
