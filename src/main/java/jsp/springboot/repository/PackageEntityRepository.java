package jsp.springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import jsp.springboot.entity.PackageEntity;
import jsp.springboot.enums.PackageType;

@Repository
public interface PackageEntityRepository extends JpaRepository<PackageEntity,Integer>{
	
	@Query("select p from PackageEntity p where p.packageType=:packageType")
	List<PackageEntity> getByPackageType(PackageType packageType);

}
