package com.stephen.exception;


import com.stephen.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/*
* 全局异常处理器
* */
/*
@RestControllerAdvice允许你将原本散落在各个 Controller 中的重复逻辑
（如异常处理、数据转换、预设参数）抽离出来，集中在一个类中管理。
*/
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /*
    * @ExceptionHandler 是一个方法级别的注解。
    * 它的作用是：当 Controller 中的业务方法抛出异常时，
    * Spring 会自动拦截该异常，并寻找一个标注了
    * @ExceptionHandler 且匹配该异常类型的方法来执行。
    * */
    @ExceptionHandler
    public Result handleException(Exception e) {
        log.error("程序出错了~",e);
        return Result.error("出错啦,请联系管理员~");
    }

    @ExceptionHandler
    public Result handleDuplicateException(DuplicateKeyException e) {
        log.error("检测到数据重复:", e);
        String message = e.getMessage();
        int i = message.indexOf("Duplicate entry");
        String errMsg = message.substring(i);
        String[] s = errMsg.split(" ");
        return Result.error(s[2]+"重复");
    }

    @ExceptionHandler
    public Result handleBusinessException(BusinessException e) {
        log.info("不可删除有学生关联的班级");
        // 这里的 e.getMessage() 就是上面 throw 出来的字符串
        // 将其封装在 Result 对象中返回给前端显示
        return Result.error(e.getMessage());
    }
}
