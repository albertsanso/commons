package org.albertsanso.commons.query;

public class DomainQueryResponse<T> {
    private final boolean success;
    private final T response;

    private DomainQueryResponse(boolean success, T response) {
        this.success = success;
        this.response = response;
    }

    public static <T> DomainQueryResponse<T> sucessResponse(T response) {
        return new DomainQueryResponse<>(true, response);
    }

    public static <T> DomainQueryResponse<T> failResponse(T response) {
        return new DomainQueryResponse<>(false, response);
    }

    public boolean isSuccess() {
        return success;
    }

    public T getResponse() {
        return response;
    }
}
