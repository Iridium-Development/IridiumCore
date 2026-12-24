package com.iridium.iridiumcore.utils;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.CompletableFuture;

// Looking methods up keeps working when the version format changes, and the Spigot API we compile against doesn't have them
class PaperMethods {

    static Method find(Class<?> type, String name, Class<?>... parameterTypes) {
        try {
            return type.getMethod(name, parameterTypes);
        } catch (NoSuchMethodException exception) {
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    static <T> CompletableFuture<T> invoke(Method method, Object target, Object... arguments) {
        try {
            return (CompletableFuture<T>) method.invoke(target, arguments);
        } catch (InvocationTargetException exception) {
            CompletableFuture<T> failedFuture = new CompletableFuture<>();
            failedFuture.completeExceptionally(exception.getCause());
            return failedFuture;
        } catch (IllegalAccessException exception) {
            throw new IllegalStateException(exception);
        }
    }
}
