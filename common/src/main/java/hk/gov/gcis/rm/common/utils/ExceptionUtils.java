package hk.gov.gcis.rm.common.utils;

// import Java standard package(s) -- BEGIN
import java.lang.reflect.InvocationTargetException;

import java.rmi.RemoteException;

import jakarta.ejb.EJBException;
// import Java standard package(s) -- END

// import third-party package(s) -- BEGIN
// import third-party package(s) -- END

// import internal library package(s) -- BEGIN
// import internal library package(s) -- END

// import module package(s) -- BEGIN
// import module package(s) -- END

/**
 *	Utility class for manipulating Java exceptions.
 */
public class ExceptionUtils
{
	// public constant(s) -- BEGIN
	// public constant(s) -- END

	// public data member(s) -- BEGIN
	// public data member(s) -- END

	// public method(s) -- BEGIN
	/**
	 *	Retrieve the inner exception class from a (probably wrapped) exception.
	 *
	 *	This class will extract the inner exception nested in a series of
	 *	RemoteExcpetion, EJBException and InvocationTargetException.
	 *
	 *	@param throwable the original exception.
	 *
	 *	@return the unwrapped exception.
	 */
	public static Throwable extractInnerThrowable(Throwable throwable)
	{
		Throwable innerThrowable = null;
		Throwable currentThrowable = throwable;

		while (true)
		{
			if (currentThrowable instanceof RemoteException exception)
				innerThrowable = exception.detail;
			else if (currentThrowable instanceof EJBException exception)
				innerThrowable = exception.getCausedByException();
			else if (currentThrowable instanceof InvocationTargetException exception)
				innerThrowable = exception.getTargetException();
			else
				return currentThrowable;

			if (innerThrowable == null) return currentThrowable;

			currentThrowable = innerThrowable;
			innerThrowable = null;
		}
	}

	/**
	 *	Check whether an exception is a wrapped excpetion containing the
	 *	exception with the specified type.
	 *
	 *	@param throwable the excpetion to be checked.
	 *	@param targetClass type of the nested exception.
	 *
	 *	@return true if there is a nested exception with the specified type wrapped in the provided exception, false otherwise.
	 */
	public static boolean contains(Throwable throwable, Class targetClass)
	{
		Throwable innerThrowable = null;
		Throwable currentThrowable = throwable;

		while (true)
		{
			if (targetClass.isAssignableFrom(currentThrowable.getClass())) return true;

			if (currentThrowable instanceof RemoteException exception)
				innerThrowable = exception.detail;
			else if (currentThrowable instanceof EJBException exception)
				innerThrowable = exception.getCausedByException();
			else if (currentThrowable instanceof InvocationTargetException exception)
				innerThrowable = exception.getTargetException();
			else
				innerThrowable = currentThrowable.getCause();

			if (innerThrowable == null) return false;

			currentThrowable = innerThrowable;
			innerThrowable = null;
		}
	}
	// public method(s) -- END

	// protected constant(s) -- BEGIN
	// protected constant(s) -- END

	// protected method(s) -- BEGIN
	// protected method(s) -- END

	// private method(s) -- BEGIN
	// private method(s) -- END

	// private data member(s) -- BEGIN
	// private data member(s) -- END

	// private constant(s) -- BEGIN
	// private constant(s) -- END
}
