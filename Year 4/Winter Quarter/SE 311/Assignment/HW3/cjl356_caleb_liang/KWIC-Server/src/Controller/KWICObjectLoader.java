package Controller;
import java.lang.reflect.Constructor;

// KWICObjectLoader class to dynamically load and instantiate classes by name
public class KWICObjectLoader extends ClassLoader {
	// Method to load an object with no constructor parameters
    public Object loadObject(String className) {
        return loadObject(className, new Class<?>[0], new Object[0]);
    }

	// Method to load an object given its class name, constructor parameter types, and values
    public Object loadObject(String className, Class<?>[] paramTypes, Object[] paramValues) {
        try {
            // Create a new ClassLoader 
            ClassLoader loader = this.getClass().getClassLoader();
        
            // Load the target class using its name
            Class<?> aClass = loader.loadClass(className);

            // Create a new instance from the loaded class using the specified constructor
            Constructor<?> constructor = aClass.getConstructor(paramTypes);
            Object obj = constructor.newInstance(paramValues);

            // Return the instance
            return obj;
        } catch (Exception e) {
			// Handle exceptions related to class loading and instantiation
			System.out.println("Error: Unable to load class " + className);
            e.printStackTrace();
        }
		// Return null if loading or instantiation fails
        return null;
    }

}