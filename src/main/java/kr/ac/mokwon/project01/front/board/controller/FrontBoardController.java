package kr.ac.mokwon.project01.front.board.controller;

import jakarta.servlet.http.HttpServletRequest;
import kr.ac.mokwon.project01.front.board.service.impl.FrontBoardSerivceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashMap;
import java.util.Map;

@RequestMapping("/board")
@Controller
public class FrontBoardController {

    @Autowired
    private FrontBoardSerivceImpl frontBoradServiceImpl;
    // 의존성 역전

    @GetMapping("/list")
    public String boardList(Model model) {

        HashMap<String, Object> dataMap = new HashMap<>();
        Map<String, Object> resultMap = frontBoradServiceImpl.selectBoardListService(dataMap);

        model.addAttribute("result", resultMap);

        return "front/board/list";
    }

    @GetMapping("/detail/{reg_no}")
    public String boardDetail(Model model, @PathVariable int reg_no) {

        HashMap<String, Object> dataMap = new HashMap<>();

        dataMap.put("reg_no", reg_no);
        Map<String, Object> resultMap = frontBoradServiceImpl.selectOneBoardService(dataMap);

        model.addAttribute("result", resultMap);

        return "front/board/detail";
    }

    @GetMapping("/insert")
    public String boardInsertPage (
        Model model
    ) {

        return "front/board/insert";
    }

    @PostMapping("/modify")
    public String boardModifyPage (
            Model model,
            HttpServletRequest request
    ) {
        HashMap<String, Object> dataMap = new HashMap<>();

        int reg_no = Integer.parseInt(request.getParameter("reg_no"));
        dataMap.put("reg_no", reg_no);

        Map<String, Object> resultMap = frontBoradServiceImpl.selectOneBoardService(dataMap);
        model.addAttribute("result", resultMap);

        return "front/board/modify";
    }

    @PostMapping("/register")
    public String registerBoardArticle (
            Model model,
            HttpServletRequest request
    ) {
        HashMap<String, Object> dataMap = new HashMap<>();

        String title = request.getParameter("title");
        String contents = request.getParameter("contents");

        dataMap.put("title", title);
        dataMap.put("contents", contents);


        Map<String, Object> resultMap = frontBoradServiceImpl.insertBoardService(dataMap);
        boolean result = (boolean) resultMap.get("result");

        if (result) {
            return "redirect:/board/list";
        } else {
            return "redirect:/error";
        }
    }

    @PostMapping("/update")
    public String updateBoardArticle (
            Model model,
            HttpServletRequest request
    ) {
        HashMap<String, Object> dataMap = new HashMap<>();

        int reg_no = Integer.parseInt(request.getParameter("reg_no"));
        String title = request.getParameter("title");
        String contents = request.getParameter("contents");

        dataMap.put("reg_no", reg_no);
        dataMap.put("title", title);
        dataMap.put("contents", contents);

        Map<String, Object> resultMap = frontBoradServiceImpl.updateBoardService(dataMap);
        boolean result = (boolean) resultMap.get("result");

        if (result) {
            return "redirect:/board/list";
        } else {
            return "redirect:/error";
        }
    }

    @PostMapping("/delete")
    public String deleteBoardArticle (
            Model model,
            HttpServletRequest request
    ) {
        HashMap<String, Object> dataMap = new HashMap<>();

        int reg_no = Integer.parseInt(request.getParameter("reg_no"));
        dataMap.put("reg_no", reg_no);

        Map<String, Object> resultMap = frontBoradServiceImpl.deleteBoardService(dataMap);
        boolean result = (boolean) resultMap.get("result");

        if (result) {
            return "redirect:/board/list";
        } else {
            return "redirect:/error";
        }
    }
}