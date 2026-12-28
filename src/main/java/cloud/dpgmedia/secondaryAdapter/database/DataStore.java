package cloud.dpgmedia.secondaryAdapter.database;

import cloud.dpgmedia.application.types.Person;
import cloud.dpgmedia.application.types.Wish;
import cloud.dpgmedia.application.types.WishFulfillment;
import cloud.dpgmedia.secondaryAdapter.customExceptions.CustomSQLException;

import java.sql.SQLException;

public interface DataStore {
	public void storeWish(Wish newWish) throws Exception;
	public Wish getWish(Integer id) throws Exception;
	public String getWishOverview() throws Exception;
	public void updateWish(Integer id, Wish wish) throws SQLException;

	public void storePerson(Person newPerson) throws Exception;
	public Person getPerson(Integer id) throws Exception;
	public String getPersonOverview() throws Exception;
	public void updatePerson(Integer id, Person person) throws Exception;
	public void updatePersonWishCount(int id) throws Exception;

	public void saveFulfillment(WishFulfillment fulfillment) throws SQLException;
	public boolean isWishFulfilled(Integer wishId) throws SQLException;
	public String getFulfillmentOverview() throws Exception;

	public void startTransaction() throws CustomSQLException;
	public void commitTransaction() throws CustomSQLException;
	public void rollbackTransaction() throws CustomSQLException;
}
