<template> 


    <div>
        <div class="row card-container">
            <div class="col roomPhoto-card" v-for="roomPhoto in roomPhotos" :key="roomPhoto.roomPhotoId">
                <div class="roomPhoto-info">
                
                         <div class="roomPhoto-image">
                            <img :src="require('@/assets/a01.png')" alt="RoomPhoto image" class="roomPhoto-img" />
                        </div>

        		<div class="roomPhoto-name"><a :href="'#roomPhoto/' +  roomPhoto.roomPhotoId"  target="_blank" class="roomPhoto-link">{{ roomPhoto.roomId }}</a></div>
		  	        		<div class="roomPhoto-detail">{{ roomPhoto.photoUrl }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        roomPhotos: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.roomPhoto-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.roomPhoto-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.roomPhoto-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.roomPhoto-info {
    margin-top: 0px;
}

.roomPhoto-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.roomPhoto-details p {
    margin-top: 0px;
    text-align: left;
}

.roomPhoto-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.roomPhoto-image {
	height: 200px;

}

.roomPhoto-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
