package jsp.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jsp.springboot.DTO.ResponseStructure;
import jsp.springboot.entity.PackageEntity;
import jsp.springboot.enums.PackageType;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordFoundException;
import jsp.springboot.repository.PackageEntityRepository;

@Service
public class PackageEntityService {
	
	@Autowired
	private PackageEntityRepository packageEntityRepository; 
	
	public ResponseEntity<ResponseStructure<List<PackageEntity>>> getAllPackage(){
		ResponseStructure<List<PackageEntity>> res=new ResponseStructure<>();
		List<PackageEntity> pe=packageEntityRepository.findAll();
		if(pe.isEmpty())
			throw new NoRecordFoundException("Record Not Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("All Package Entities");
			res.setData(pe);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<PackageEntity>> getPackageById(Integer id){
		ResponseStructure<PackageEntity> res=new ResponseStructure<>();
		Optional<PackageEntity> opt=packageEntityRepository.findById(id);
		if(opt.isPresent()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Package Based on Id");
			res.setData(opt.get());
		}
		else
			throw new IdNotFoundException("Provide a Valid id");
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<PackageEntity>>> getPackageByType(PackageType packageType){
		ResponseStructure<List<PackageEntity>> res=new ResponseStructure<>();
		List<PackageEntity> pe=packageEntityRepository.getByPackageType(packageType);
		if(pe.isEmpty())
			throw new NoRecordFoundException("Record Not Found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Package By Type");
			res.setData(pe);
		}
		return new ResponseEntity<>(res,HttpStatus.OK);
	}

}
