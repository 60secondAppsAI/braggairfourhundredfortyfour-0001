import http from "../http-common"; 

class PropertyInsuranceService {
  getAllPropertyInsurances(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/propertyInsurance/propertyInsurances`, searchDTO);
  }
 

  get(propertyInsuranceId) {
    return this.getRequest(`/propertyInsurance/${propertyInsuranceId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/propertyInsurance?field=${matchData}`, null);
  }

  addPropertyInsurance(data) {
    return http.post("/propertyInsurance/addPropertyInsurance", data);
  }

  update(data) {
  	return http.post("/propertyInsurance/updatePropertyInsurance", data);
  }
  
  uploadImage(data,propertyInsuranceId) {
  	return http.postForm("/propertyInsurance/uploadImage/"+propertyInsuranceId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new PropertyInsuranceService();
