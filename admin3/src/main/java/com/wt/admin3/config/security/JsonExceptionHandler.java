package com.wt.admin3.config.security;

import com.aizuda.easy.security.handler.AbstractFunctionHandler;
import com.aizuda.easy.security.handler.RepFunctionHandler;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;


@Component
public class JsonExceptionHandler extends AbstractFunctionHandler implements RepFunctionHandler {
    @Override
    public String exec(HttpServletResponse response, String json) {
//        // 解决两个code 问题
//        if (StrUtil.isBlank(json)) {
//            return json;
//        }
//        String regex = "\\{[\\s\\S]*?\\}";
//        Pattern pattern = Pattern.compile(regex);
//        Matcher matcher = pattern.matcher(json);
//        List<String> jsonStrings = new ArrayList<>();
//        while (matcher.find()) {
//            jsonStrings.add(matcher.group());
//        }
//        for (String jsonString : jsonStrings) {
//            try {
//                Rep<?> rep = mapper.readValue(jsonString, Rep.class);
//                if (rep.getCode() != 200) {
//                    json = jsonString;
//                }
//            }catch (Exception ignored){}
//        }
        return json;
    }

    @Override
    public Integer getIndex() {
        return 20;
    }
}
