import http from "../http-common"; 

class PropertyLocationService {
  getAllPropertyLocations(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/propertyLocation/propertyLocations`, searchDTO);
  }
 

  get(propertyLocationId) {
    return this.getRequest(`/propertyLocation/${propertyLocationId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/propertyLocation?field=${matchData}`, null);
  }

  addPropertyLocation(data) {
    return http.post("/propertyLocation/addPropertyLocation", data);
  }

  update(data) {
  	return http.post("/propertyLocation/updatePropertyLocation", data);
  }
  
  uploadImage(data,propertyLocationId) {
  	return http.postForm("/propertyLocation/uploadImage/"+propertyLocationId, data);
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

export default new PropertyLocationService();
