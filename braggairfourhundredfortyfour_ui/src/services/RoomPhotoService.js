import http from "../http-common"; 

class RoomPhotoService {
  getAllRoomPhotos(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/roomPhoto/roomPhotos`, searchDTO);
  }
 

  get(roomPhotoId) {
    return this.getRequest(`/roomPhoto/${roomPhotoId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/roomPhoto?field=${matchData}`, null);
  }

  addRoomPhoto(data) {
    return http.post("/roomPhoto/addRoomPhoto", data);
  }

  update(data) {
  	return http.post("/roomPhoto/updateRoomPhoto", data);
  }
  
  uploadImage(data,roomPhotoId) {
  	return http.postForm("/roomPhoto/uploadImage/"+roomPhotoId, data);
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

export default new RoomPhotoService();
