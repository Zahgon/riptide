package org.zalando.riptide.soap;

import jakarta.xml.soap.SOAPFault;
import jakarta.xml.ws.soap.SOAPFaultException;
import org.zalando.fauxpas.ThrowingConsumer;
import org.zalando.riptide.Route;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;
import static org.springframework.http.HttpStatus.OK;
import static org.zalando.riptide.Bindings.on;
import static org.zalando.riptide.Navigators.status;
import static org.zalando.riptide.Route.call;
import static org.zalando.riptide.RoutingTree.dispatch;

public final class SOAPRoute {

    private SOAPRoute() {
    }

    public static <T> Route soap(final Class<T> type, final ThrowingConsumer<T, ? extends Exception> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Route soap(final Route route) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
