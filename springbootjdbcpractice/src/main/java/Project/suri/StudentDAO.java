package Project.suri;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StudentDAO {

    @Autowired
    private JdbcTemplate jdbc;

    // Create table
    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS student (" +
                     "id INT PRIMARY KEY AUTO_INCREMENT, " +
                     "name VARCHAR(100), " +
                     "branch VARCHAR(50))";

        jdbc.execute(sql);
    }

    // Insert data
    public void insertData(model st) {
        String sql = "INSERT INTO student(name, branch) VALUES (?, ?)";

        jdbc.update(sql, st.getName(), st.getBranch());
    }
    public List<model> show() {
    	String sql="select * from student";
    	return  jdbc.query(sql,new BeanPropertyRowMapper<>(model.class));
    }

	public List<model> single(String name) {
		// TODO Auto-generated method stub
		String sql="select * from student where name=?";
		return jdbc.query(sql,new BeanPropertyRowMapper<>(model.class),name);
		
	}
	public int update(model st) {
		String sql="update student set name=?,branch=? where id=?";
		return jdbc.update(sql,st.getName(),st.getBranch(),st.getId());
	}
	
	public int Delete(int st) {
		// TODO Auto-generated method stub
		String sql="delete from student where id=?";
		return jdbc.update(sql,st);
	}

	public void insert_at(model st) {
		// TODO Auto-generated method stub
		String sql="insert into student(id,name,branch) values (?,?,?)";
		jdbc.update(sql, st.getId(),st.getName(),st.getBranch());
	}

	public List<model> stdnames(String name) {
		// TODO Auto-generated method stub
		String sql="select * from student where branch=?";
		return  jdbc.query(sql,new BeanPropertyRowMapper<>(model.class),name);
	}
}