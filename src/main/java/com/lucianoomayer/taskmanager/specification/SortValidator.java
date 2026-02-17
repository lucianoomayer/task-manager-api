package com.lucianoomayer.taskmanager.specification;

import com.lucianoomayer.taskmanager.exception.BusinessException;
import org.springframework.data.domain.Sort;
import java.util.List;
import java.util.Set;

public class SortValidator {

    private static final Set<String> ALLOWED_FIELDS = Set.of(
            "title",
            "priority",
            "createdAt",
            "dueDate",
            "status"
    );

    public static void validate(Sort sort) {
        if (sort == null || sort.isUnsorted()) {
            return;
        }

        List<String> invalidFields = sort.stream()
                .map(Sort.Order::getProperty)
                .filter(field -> !ALLOWED_FIELDS.contains(field))
                .toList();

        if (!invalidFields.isEmpty()) {
            throw new BusinessException(
                    "sort",
                    "Invalid sort fields: " + String.join(", ", invalidFields) +
                            ". Allowed fields: " + String.join(", ", ALLOWED_FIELDS)
            );
        }
    }
}
