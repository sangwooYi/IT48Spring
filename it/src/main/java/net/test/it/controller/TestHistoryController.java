package net.test.it.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.test.it.dto.TestHistoryDto;
import net.test.it.service.TestHistoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/test")
public class TestHistoryController {

    private final TestHistoryService testHistoryService;

    @GetMapping("/join")
    public String goTestForm(Model model,
                             @RequestParam(name="err", defaultValue = "") String err) {

        String message = "";
        if (StringUtils.hasText(err)) {
            message = err;
        }
        model.addAttribute("err", message);
        model.addAttribute("testHistory", new TestHistoryDto());

        return "test/testForm";
    }

    @PostMapping("/join")
    public String saveTest(@ModelAttribute TestHistoryDto testHistoryDto,
                           RedirectAttributes redirectAttributes) {

        log.info("Test : {}", testHistoryDto);

        try {
            testHistoryService.saveTestHistory(testHistoryDto);
        } catch (Exception e) {
            redirectAttributes.addAttribute("err", e.getMessage());
            return "redirect:/test/join";
        }

        return "redirect:/test/history";

    }

    @GetMapping("/history")
    public String goHistory(@RequestParam(defaultValue = "") String sortCategory,
                            Model model) {

        List<TestHistoryDto> testHistoryList = testHistoryService.findAll(sortCategory);
        model.addAttribute("testHistoryList", testHistoryList);

        return "test/testHistory";
    }

    @GetMapping("/remove")
    public String goRemove(@RequestParam String mailAddress,
                           Model model) {

        TestHistoryDto testHistoryDto = null;
        try {
            testHistoryDto = testHistoryService.findByMailAddress(mailAddress);
        } catch (Exception e) {
            return "redirect:/test/history";
        }
        model.addAttribute("testHistory", testHistoryDto);
        return "test/removeForm";
    }

    @PostMapping("/remove")
    public String removeTest(@RequestParam String mailAddress) {

        log.info("mail = {}", mailAddress);

        testHistoryService.removeTestHistory(mailAddress);

        return "redirect:/test/history";
    }
}
