package cloud.dpgmedia.secondaryAdapter.database;

import cloud.dpgmedia.application.customExceptions.WishAlreadyFulfilledException;
import cloud.dpgmedia.application.types.*;
import cloud.dpgmedia.secondaryAdapter.customExceptions.CustomSQLException;
import cloud.dpgmedia.secondaryAdapter.customExceptions.DBRecordNotFoundException;

import java.sql.*;
import java.time.LocalDate;

public class PostgresqlDB implements DataStore {
	private final Connection connection;

	public PostgresqlDB() throws Exception {
		String password = System.getenv("DB_PASSWORD");
		String username = System.getenv("DB_USER");
		String dbPath = System.getenv("DB_URL");

		this.connection = DriverManager.getConnection(dbPath, username, password);
	}

	@Override
	public void storeWish(Wish newWish) throws CustomSQLException {
		String sql = "INSERT INTO wishes (product_name, quantity, person_id) VALUES (?, ?, ?)";

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, newWish.getProductName());
			statement.setInt(2, newWish.getQuantity());
			statement.setInt(3, newWish.getPersonId());
			statement.executeUpdate();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
			throw new CustomSQLException("Error: Couldn't add wish to Wishes table");
		}
	}

	@Override
	public String getWishOverview() throws CustomSQLException {
		String sql = "SELECT * FROM wishes";

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			ResultSet result = statement.executeQuery();
			if (!result.next())
				return "Wishes list is empty!";

			StringBuilder wishesString = new StringBuilder();
			do {
				int id = result.getInt("id");
				String productName = result.getString("product_name");
				int quantity = result.getInt("quantity");
				int personId = result.getInt("person_id");
				Wish wish = new Wish(id, productName, quantity, personId);
				wishesString.append(wish.toString());
			} while (result.next());

			return wishesString.toString();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
			throw new CustomSQLException("Error: Couldn't retrieve wishes from database");
		}
	}

	public Wish getWish(Integer id) throws Exception {
		String checkSql = "SELECT * FROM wishes WHERE id = ?";

		try (PreparedStatement checkStatement = connection.prepareStatement(checkSql)) {
			checkStatement.setInt(1, id);
			try (ResultSet result = checkStatement.executeQuery()) {
				if (!result.next())
					throw new DBRecordNotFoundException("Wish with id " + id + " was not found");
				return new Wish(
						result.getInt("id"),
						result.getString("product_name"),
						result.getInt("quantity"),
						result.getInt("person_id")
				);
			}
		} catch (DBRecordNotFoundException e) {
			throw new DBRecordNotFoundException(e.getMessage());
		} catch (SQLException e) {
			throw new SQLException("Could not retrieve wish", e);
		}
	}

	public void updateWish(Integer id, Wish wish) throws SQLException {
		String sql = "UPDATE wishes SET product_name = ?, quantity = ? WHERE id = ?";

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, wish.getProductName());
			statement.setInt(2, wish.getQuantity());
			statement.setInt(3, id);

			statement.executeUpdate();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
			throw new CustomSQLException("Error: Couldn't update wish");
		}
	}

	////////////// PERSON
	@Override
	public void storePerson(Person newPerson) throws CustomSQLException {
		String sql = "INSERT INTO persons (first_name, last_name, date_of_birth, behavior, latitude, longitude) VALUES (?, ?, ?, ?::behavior, ?, ?);";

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, newPerson.getFirstName());
			statement.setString(2, newPerson.getLastName());
			statement.setDate(3, Date.valueOf(newPerson.getDateOfBirth()));
			statement.setString(4, newPerson.getBehavior().name());
			statement.setDouble(5, newPerson.getLatitude());
			statement.setDouble(6, newPerson.getLongitude());

			statement.executeUpdate();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
			throw new CustomSQLException("Error: Couldn't add person to Persons table");
		}
	}

	public Person getPerson(Integer id) throws Exception {
		String checkSql = "SELECT * FROM persons WHERE id = ? FOR UPDATE";

		try (PreparedStatement checkStatement = connection.prepareStatement(checkSql)) {
			checkStatement.setInt(1, id);
			try (ResultSet result = checkStatement.executeQuery()) {
				if (!result.next()) {
					throw new DBRecordNotFoundException("Person with id " + id + " was not found");
				}
				return new Person(
							result.getInt("id"),
							result.getString("first_name"),
							result.getString("last_name"),
							result.getDate("date_of_birth").toLocalDate(),
							Behavior.valueOf(result.getString("behavior")),
							result.getDouble("latitude"),
							result.getDouble("longitude"),
							result.getInt("wish_count")
						);
			}
		} catch (DBRecordNotFoundException e) {
			throw e;
		} catch (SQLException e) {
			throw new CustomSQLException("Could not check person");
		}
	}

	public void updatePerson(Integer id, Person person) throws Exception {
		String sql = """
            UPDATE persons
            SET first_name = ?,
                last_name = ?,
                date_of_birth = ?,
                behavior = ?::behavior,
                latitude = ?,
                longitude = ?
            WHERE id = ?
            """;

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, person.getFirstName());
			statement.setString(2, person.getLastName());
			statement.setDate(3, Date.valueOf(person.getDateOfBirth()));
			statement.setString(4, person.getBehavior().name());
			statement.setDouble(5, person.getLatitude());
			statement.setDouble(6, person.getLongitude());
			statement.setInt(7, id);

			statement.executeUpdate();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
			throw new CustomSQLException("Error: Couldn't update person in Persons database");
		}
	}

	public void updatePersonWishCount(int id) throws Exception {
		String sql = "UPDATE persons SET wish_count = wish_count + 1 WHERE id = ?";

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			int result = statement.executeUpdate();
			if (result == 0)
				throw new CustomSQLException("Couldn't update person wish count");
		} catch (SQLException e) {
			System.out.println(e.getMessage());
			throw new CustomSQLException("Error: Couldn't add person to Persons database");
		}
	}

	@Override
	public String getPersonOverview() throws CustomSQLException {
		String sql = "SELECT * FROM persons";

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			ResultSet result = statement.executeQuery();
			if (!result.next())
				return "Person list is empty!";

			StringBuilder personsString = new StringBuilder();
			do {
				int id = result.getInt("id");
				String firstName = result.getString("first_name");
				String lastName = result.getString("last_name");
				LocalDate dateOfBirth = result.getDate("date_of_birth").toLocalDate();
				Behavior behavior = Behavior.valueOf(result.getString("behavior"));
				double latitude = result.getDouble("latitude");
				double longitude = result.getDouble("longitude");
				int wishCount = result.getInt("wish_count");

				Person wish = new Person(id, firstName, lastName, dateOfBirth, behavior, latitude, longitude, wishCount);

				personsString.append(wish.toString());
			} while (result.next());
			return personsString.toString();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
			throw new CustomSQLException("Error: Couldn't retrieve persons from database");
		}
	}


	//////////////////// FULFILLMENT
	public void saveFulfillment(WishFulfillment fulfillment) throws SQLException {

		String sql = """
        INSERT INTO wish_fulfillments (
            wish_id, datetime, max_hash, nonce,
            product_name, latitude, longitude, santa_hash
        )
        VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

		WorkHeader header = fulfillment.fulfillmentRecord().workHeader();

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, fulfillment.wishId());
			statement.setTimestamp(
					2, Timestamp.valueOf(header.datetime())
			);
			statement.setString(3, header.maxHash());
			statement.setLong(4, header.nonce());
			statement.setString(5, header.productName());
			statement.setDouble(6, header.latitude());
			statement.setDouble(7, header.longitude());
			statement.setString(
					8, fulfillment.fulfillmentRecord().santaHash()
			);

			statement.executeUpdate();
		} catch (SQLException e) {
			// 23505 = unique_violation: another request already fulfilled this wish
			if ("23505".equals(e.getSQLState()))
				throw new WishAlreadyFulfilledException("Wish with id " + fulfillment.wishId() + " has already been fulfilled");
			throw e;
		}
	}

	@Override
	public String getFulfillmentOverview() throws CustomSQLException {
		String sql = "SELECT * FROM wish_fulfillments";

		try (PreparedStatement statement = connection.prepareStatement(sql);
			 ResultSet result = statement.executeQuery()) {
			if (!result.next())
				return "Fulfillment list is empty!";

			StringBuilder fulfillmentsString = new StringBuilder();
			do {
				WorkHeader header = new WorkHeader(
						result.getTimestamp("datetime").toLocalDateTime(),
						result.getString("max_hash"),
						result.getLong("nonce"),
						result.getString("product_name"),
						result.getDouble("latitude"),
						result.getDouble("longitude")
				);
				FulfillmentRecord record = new FulfillmentRecord(header, result.getString("santa_hash"));
				WishFulfillment fulfillment = new WishFulfillment(result.getInt("wish_id"), record);
				fulfillmentsString.append(fulfillment.toString());
			} while (result.next());

			return fulfillmentsString.toString();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
			throw new CustomSQLException("Error: Couldn't retrieve wish fulfillments from database");
		}
	}

	public boolean isWishFulfilled(Integer wishId) throws SQLException {
		String sql = """
        SELECT EXISTS (
            SELECT 1
            FROM wish_fulfillments
            WHERE wish_id = ?
        )
        """;

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, wishId);

			try (ResultSet result = statement.executeQuery()) {
				result.next();
				return result.getBoolean(1);
			}
		}
	}

	//////////////////// UTIL
	public void startTransaction() throws CustomSQLException {
		try {
			connection.setAutoCommit(false);
		} catch (SQLException e) {
			System.out.println("Failed starting transaction");
			throw new CustomSQLException("Database error");
		}
	}
	public void commitTransaction() throws CustomSQLException {
		try {
			connection.commit();
			connection.setAutoCommit(true);
		} catch (SQLException e) {
			System.out.println("Failed commiting transaction");
			throw new CustomSQLException("Database error");
		}
	}
	public void rollbackTransaction() throws CustomSQLException {
		try {
			connection.rollback();
			connection.setAutoCommit(true);
		} catch (SQLException e) {
			System.out.println("Failed rolling back transaction");
			throw new CustomSQLException("Database error");
		}
	}

	public void close() throws SQLException {
		connection.close();
	}
}
