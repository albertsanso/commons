package org.albertsanso.commons.query;

public interface QueryBus {
    <R> DomainQueryResponse<R> push(DomainQuery query);
    void registerHandler(DomainQueryHandler<?, ?> handler);
}
