package jsp.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jsp.springboot.DTO.ResponseStructure;
import jsp.springboot.entity.PackageEntity;
import jsp.springboot.enums.PackageType;
import jsp.springboot.service.PackageEntityService;

@RequestMapping("/packageEntity")
@RestController
public class PackageEntityController {
	
	@Autowired
	private PackageEntityService packageEntityService;
	
	@GetMapping("/allPackage")
	public ResponseEntity<ResponseStructure<List<PackageEntity>>> getAllPackage(){
		return packageEntityService.getAllPackage();
	}
	
	@GetMapping("/packageById/{id}")
	public ResponseEntity<ResponseStructure<PackageEntity>> getPackageById(@PathVariable Integer id){
		return packageEntityService.getPackageById(id);
	}
	
	@GetMapping("/packageByType/{packageType}")
	public ResponseEntity<ResponseStructure<List<PackageEntity>>>
	getPackageByType(@PathVariable PackageType packageType){
		return packageEntityService.getPackageByType(packageType);
	}

}
