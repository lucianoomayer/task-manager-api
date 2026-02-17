package com.lucianoomayer.taskmanager.specification;

import com.lucianoomayer.taskmanager.dto.TaskFilterDTO;
import com.lucianoomayer.taskmanager.entity.Task;
import com.lucianoomayer.taskmanager.entity.TaskPriority;
import com.lucianoomayer.taskmanager.entity.TaskStatus;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class TaskSpecification {
    public static Specification<Task> fromFilter(TaskFilterDTO filter) {
        Specification<Task> spec = Specification.allOf();

        if (filter.title() != null && !filter.title().isBlank()) {
            spec = spec.and(titleContains(filter.title()));
        }

        if (filter.dueDate() != null) {
            spec = spec.and(toDueDate(filter.dueDate()));
        }

        if (filter.status() != null) {
            spec = spec.and(hasStatus(filter.status()));
        }

        if (filter.priority() != null) {
            spec = spec.and(hasPriority(filter.priority()));
        }

        return spec;
    }

    public static Specification<Task> titleContains(String str){
        return (root, query, cb) ->
                cb.like(
                        cb.lower(root.get("title")),
                        "%" + str.toLowerCase() + "%"
                );
    }

    public static Specification<Task> toDueDate(LocalDate dueDate){
        return (root, query, cb) ->
                cb.lessThanOrEqualTo(root.get("dueDate"), dueDate);
    }

    public static Specification<Task> hasStatus(TaskStatus status){
        return (root, query, cb) ->
                cb.equal(root.get("status"), status);
    }

    public static Specification<Task> hasPriority(TaskPriority priority){
        return (root, query, cb) ->
                cb.equal(root.get("priority"), priority);
    }

    public static Specification<Task> orderByPriority(Sort.Direction direction){
        return (root, query, cb) -> {
            var priorityOrder = cb.selectCase(root.get("priority"))
                    .when(TaskPriority.LOW, 1)
                    .when(TaskPriority.MEDIUM, 2)
                    .when(TaskPriority.HIGH, 3)
                    .otherwise(4);

            if (direction.isAscending()) {
                query.orderBy(cb.asc(priorityOrder));
            } else {
                query.orderBy(cb.desc(priorityOrder));
            }

            return cb.conjunction();
        };
    }

    public static Specification<Task> orderByStatus(Sort.Direction direction){
        return (root, query, cb) -> {
            var statusOrder = cb.selectCase(root.get("status"))
                    .when(TaskStatus.CANCELED, 1)
                    .when(TaskStatus.TODO, 2)
                    .when(TaskStatus.IN_PROGRESS, 3)
                    .when(TaskStatus.DONE, 4)
                    .otherwise(5);

            if (direction.isAscending()) {
                query.orderBy(cb.asc(statusOrder));
            } else {
                query.orderBy(cb.desc(statusOrder));
            }

            return cb.conjunction();
        };
    }
}
