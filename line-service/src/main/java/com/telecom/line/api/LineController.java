package com.telecom.line.api;
import com.telecom.line.domain.LineEntity;import com.telecom.line.service.LineDomainService;import org.springframework.http.HttpStatus;import org.springframework.web.bind.annotation.*;import java.util.Map;
@RestController @RequestMapping("/lines") public class LineController { private final LineDomainService service; public LineController(LineDomainService service){this.service=service;}
@PostMapping @ResponseStatus(HttpStatus.CREATED) public LineEntity create(@RequestBody Map<String,String> b){ return service.create(b.get("lineRef"), b.get("subscriberRef")); }
@PostMapping("/{lineRef}/activate") public LineEntity activate(@PathVariable String lineRef,@RequestHeader("Idempotency-Key") String key){ return service.activate(lineRef,key);} 
@PostMapping("/{lineRef}/suspend") public LineEntity suspend(@PathVariable String lineRef){ return service.updateStatus(lineRef,"SUSPENDED"); }
@PostMapping("/{lineRef}/resume") public LineEntity resume(@PathVariable String lineRef){ return service.updateStatus(lineRef,"ACTIVE"); }}
