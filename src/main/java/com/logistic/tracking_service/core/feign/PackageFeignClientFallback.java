package com.logistic.tracking_service.core.feign;

import com.logistic.tracking_service.dto.PackageFeignDto;
import com.logistic.tracking_service.exception.PackageServiceUnavailableException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class PackageFeignClientFallback implements PackageFeignClient {

    @Override
    public PackageFeignDto getPackageById(String packageId) {
        log.error("Package service is unavailable for packageId: {}", packageId);
        throw new PackageServiceUnavailableException("Package service is currently unavailable");
    }
}