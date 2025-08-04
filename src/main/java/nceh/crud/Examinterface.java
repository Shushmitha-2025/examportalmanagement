package nceh.crud;

import java.sql.SQLException;

public interface Examinterface {
	void addExamDetails() throws SQLException, ClassNotFoundException;
	void getResults() throws ClassNotFoundException, SQLException;
	void deletestd() throws ClassNotFoundException, SQLException;
	void search() throws ClassNotFoundException, SQLException;
	void updatestd() throws ClassNotFoundException, SQLException;

}
