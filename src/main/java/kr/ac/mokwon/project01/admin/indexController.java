package kr.ac.mokwon.project01.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class indexController {
    @GetMapping("/")
    public String index(Model model) {
//        model.addAttribute("title", "home :: title");
//        model.addAttribute("content", "home :: content");
//        // model
//        return "layout/layout";


        List<Map<String, Object>> list = new ArrayList<>();
        HashMap<String, Object> map = new HashMap<>();

        map.put("abc", 123);
        list.add(map);
        map.put("abc", 123);
        list.add(map);
        map.put("abc", 123);
        list.add(map);
        map.put("abc", 123);
        list.add(map);

        // for문 첫번째
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        for (Map<String, Object> m : list) {
            System.out.println(m);
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss");

        // Calender (인스턴스를 얻어서 현재 시간 출력하는 방식)
        System.out.println(sdf.format(System.currentTimeMillis()));

        String str = "Hello";
        str += "World!"; // 메모리의 재할당 발생 -> 성능 이슈가 있다.

        StringBuilder sb = new StringBuilder();
        sb.append("Hello");
        sb.append("World!");
        // 메모리가 동적으로 할당: 메모리의 재할당이 일어나지 않음

        String str1 = sb.toString();  // 메모리 할당 발생 지점

        int a = 10;
        // Integer a2 = new Integer(3);

        return "home";
    }
}
