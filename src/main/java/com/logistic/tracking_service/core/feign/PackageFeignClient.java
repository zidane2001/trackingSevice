package com.logistic.tracking_service.core.feign;

import com.logistic.tracking_service.dto.PackageFeignDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "package-service", fallback = PackageFeignClientFallback.class)
public interface PackageFeignClient {

    @GetMapping("/api/packages/{packageId}")
    PackageFeignDto getPackageById(@PathVariable String packageId);
}