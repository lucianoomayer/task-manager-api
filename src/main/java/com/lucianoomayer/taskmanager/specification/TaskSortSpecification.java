package com.lucianoomayer.taskmanager.specification;

import com.lucianoomayer.taskmanager.entity.Task;
import com.lucianoomayer.taskmanager.entity.TaskPriority;
import com.lucianoomayer.taskmanager.entity.TaskStatus;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Order;
import jakarta.persistence.criteria.Root;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class TaskSortSpecification {
    public static Specification<Task> applySorting(Pageable pageable) {
        return (root, query, cb) -> {

            List<Order> orders = new ArrayList<>();

            for (Sort.Order order : pageable.getSort()) {
                switch (order.getProperty()) {
                    case "priority" ->
                            orders.add(buildPriorityOrder(root, cb, order.getDirection()));
                    case "status" ->
                            orders.add(buildStatusOrder(root, cb, order.getDirection()));
                    default ->
                            orders.add(order.isAscending()
                                    ? cb.asc(root.get(order.getProperty()))
                                    : cb.desc(root.get(order.getProperty())));
                }
            }

            if (!orders.isEmpty()) {
                query.orderBy(orders);
            }

            return cb.conjunction();
        };
    }

    private static Order buildPriorityOrder(
            Root<Task> root,
            CriteriaBuilder cb,
            Sort.Direction direction
    ) {
        var priorityCase = cb.selectCase(root.get("priority"))
                .when(TaskPriority.LOW, 1)
                .when(TaskPriority.MEDIUM, 2)
                .when(TaskPriority.HIGH, 3)
                .otherwise(4);

        return direction.isAscending()
                ? cb.asc(priorityCase)
                : cb.desc(priorityCase);
    }

    private static Order buildStatusOrder(
            Root<Task> root,
            CriteriaBuilder cb,
            Sort.Direction direction
    ) {
        var statusCase = cb.selectCase(root.get("status"))
                .when(TaskStatus.CANCELED, 1)
                .when(TaskStatus.TODO, 2)
                .when(TaskStatus.IN_PROGRESS, 3)
                .when(TaskStatus.DONE, 4)
                .otherwise(5);

        return direction.isAscending()
                ? cb.asc(statusCase)
                : cb.desc(statusCase);
    }
}
