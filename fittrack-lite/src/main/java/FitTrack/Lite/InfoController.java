package FitTrack.Lite;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class InfoController {

    @GetMapping("/info")
    public ResponseEntity<Map<String, String>> getInfo() {
        Map<String, String> info = new LinkedHashMap<>();
        info.put("studentId", "73500");
        info.put("applicationName", "FitTrack Lite REST");
        info.put("version", "1.0.0");
        return ResponseEntity.ok(info);
    }
}
