package org.example.provider;

import org.example.api.GreetingService;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class ProviderActivator implements BundleActivator {
    private ServiceRegistration<?> registration;

    @Override
    public void start(BundleContext context) throws Exception {
        GreetingService service = new GreetingServiceImpl();

        registration = context.registerService(
                GreetingService.class.getName(), service, null
        );

        System.out.println("GreetingService registered");
    }

    @Override
    public void stop(BundleContext bundleContext) throws Exception {
        if (registration != null) {
            registration.unregister();
        }
        System.out.println("Provider stopped");
    }
}
