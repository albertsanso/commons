package org.albertsanso.commons.query;

import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.util.Objects.isNull;

@Named
public class SynchronousQueryBus implements QueryBus {

    private Map<String, DomainQueryHandler<?, ?>> registry;

    @Inject
    public SynchronousQueryBus(List<DomainQueryHandler<? extends DomainQuery, ?>> handlersList) {
        this.registry = new HashMap<>();
        if (!isNull(handlersList)) {
            handlersList.forEach(this::registerHandler);
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public <R> DomainQueryResponse<R> push(DomainQuery query) {
        DomainQueryHandler<?, ?> handler = registry.get(query.getClass().getName());
        return executeInmediately(query, handler);
    }

    @SuppressWarnings("unchecked")
    private <R> DomainQueryResponse<R> executeInmediately(DomainQuery query, DomainQueryHandler<?, ?> handler) {
        return ((DomainQueryHandler<DomainQuery, R>) handler).handle(query);
    }

    @Override
    public void registerHandler(DomainQueryHandler<?, ?> handler) {
        if (registry.containsKey(handler.handles().getName())) {
            throw new IllegalStateException("Query registered yet!");
        }
        registry.put(handler.handles().getName(), handler);
    }
}
